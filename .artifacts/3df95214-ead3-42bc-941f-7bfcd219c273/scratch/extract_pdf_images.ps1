$pdfPath = "E:\hotel\.artifacts\blueprint\PRDHA_HOTEL_Complete_Blueprint_All_Images(1).pdf"
$bytes = [System.IO.File]::ReadAllBytes($pdfPath)
$text = [System.Text.Encoding]::ASCII.GetString($bytes)
# Search for JPEG/PNG headers in PDF
$pdfStr = [System.Text.Encoding]::GetEncoding("ISO-8859-1").GetString($bytes)
$outDir = "E:\hotel\.artifacts\blueprint\extracted"
if (!(Test-Path $outDir)) { New-Item -ItemType Directory -Path $outDir | Out-Null }

# Let's find /Subtype /Image or streams
$matchesImg = [System.Text.RegularExpressions.Regex]::Matches($pdfStr, '(?s)/Subtype\s*/Image.*?stream(.*?)endstream')
Write-Host "Found $($matchesImg.Count) image streams"
$idx = 0
foreach ($m in $matchesImg) {
    $streamData = $m.Groups[1].Value
    # check for filter or raw bytes
    # Alternatively, let's search for JFIF / PNG magic bytes inside $bytes
    $idx++
}

# Also let's extract all text strings between parentheses (...) or TJ arrays
$textMatches = [System.Text.RegularExpressions.Regex]::Matches($pdfStr, '\((.*?)\)\s*Tj')
$allText = foreach ($tm in $textMatches) { $tm.Groups[1].Value }
$allText | Out-File "E:\hotel\.artifacts\blueprint\extracted_text.txt"
Write-Host "Extracted text lines: $($allText.Count)"
