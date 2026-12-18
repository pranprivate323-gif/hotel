$pdfPath = "E:\hotel\.artifacts\blueprint\PRDHA_HOTEL_Complete_Blueprint_All_Images(1).pdf"
$bytes = [System.IO.File]::ReadAllBytes($pdfPath)
$content = [System.Text.Encoding]::GetEncoding("ISO-8859-1").GetString($bytes)

# Search for text objects or strings in PDF
$results = New-Object System.Collections.Generic.List[string]
$pos = 0
while (($start = $content.IndexOf('(', $pos)) -ne -1) {
    $end = $content.IndexOf(')', $start)
    if ($end -ne -1) {
        $str = $content.Substring($start + 1, $end - $start - 1)
        if ($str.Length -gt 2) {
            $results.Add($str)
        }
        $pos = $end + 1
    } else {
        break
    }
}
Write-Host "Found $($results.Count) text strings"
$results | Select-Object -First 200 | Out-File "E:\hotel\.artifacts\blueprint\extracted_text.txt"
Get-Content "E:\hotel\.artifacts\blueprint\extracted_text.txt" | Select-Object -First 30
