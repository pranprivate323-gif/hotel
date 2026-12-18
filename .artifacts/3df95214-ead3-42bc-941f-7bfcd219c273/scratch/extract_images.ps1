$pdfPath = "E:\hotel\.artifacts\blueprint\PRDHA_HOTEL_Complete_Blueprint_All_Images(1).pdf"
$bytes = [System.IO.File]::ReadAllBytes($pdfPath)
$outDir = "E:\hotel\.artifacts\blueprint\extracted_images"
if (!(Test-Path $outDir)) { New-Item -ItemType Directory -Path $outDir | Out-Null }

# Convert bytes to string (ISO-8859-1) to find stream markers
$content = [System.Text.Encoding]::GetEncoding("ISO-8859-1").GetString($bytes)

$pos = 0
$imageCount = 0
while (($streamIdx = $content.IndexOf("stream", $pos)) -ne -1) {
    $endStreamIdx = $content.IndexOf("endstream", $streamIdx)
    if ($endStreamIdx -eq -1) { break }

    # Check if this stream is preceded by /Subtype /Image or /DCTDecode
    $objHeaderStart = $content.LastIndexOf("obj", $streamIdx)
    $header = if ($objHeaderStart -ne -1) { $content.Substring($objHeaderStart, $streamIdx - $objHeaderStart) } else { "" }

    $startData = $streamIdx + 6
    # Skip newline after stream if present
    if ($bytes[$startData] -eq 13 -and $bytes[$startData+1] -eq 10) { $startData += 2 }
    elseif ($bytes[$startData] -eq 10) { $startData += 1 }

    $endData = $endStreamIdx - 1
    # Trim trailing newline before endstream
    if ($bytes[$endData] -eq 10) { $endData-- }
    if ($bytes[$endData] -eq 13) { $endData-- }

    $length = $endData - $startData + 1
    if ($length -gt 100) {
        $imgBytes = New-Object byte[] $length
        [System.Array]::Copy($bytes, $startData, $imgBytes, 0, $length)

        # Check magic bytes for JPEG (FF D8 FF) or PNG (89 50 4E 47)
        $ext = ""
        if ($length -gt 3 -and $imgBytes[0] -eq 0xFF -and $imgBytes[1] -eq 0xD8 -and $imgBytes[2] -eq 0xFF) {
            $ext = "jpg"
        } elseif ($length -gt 4 -and $imgBytes[0] -eq 0x89 -and $imgBytes[1] -eq 0x50 -and $imgBytes[2] -eq 0x4E -and $imgBytes[3] -eq 0x47) {
            $ext = "png"
        } elseif ($header -match "/DCTDecode") {
            $ext = "jpg"
        }

        if ($ext -ne "") {
            $imageCount++
            $outFilePath = Join-Path $outDir "image_$imageCount.$ext"
            [System.IO.File]::WriteAllBytes($outFilePath, $imgBytes)
            Write-Host "Extracted image_$imageCount.$ext (Size: $length)"
        }
    }
    $pos = $endStreamIdx + 9
}
Write-Host "Total extracted images: $imageCount"
