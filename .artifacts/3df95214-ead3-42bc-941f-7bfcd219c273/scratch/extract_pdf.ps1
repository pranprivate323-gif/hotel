$pdfPath = "E:\hotel\.artifacts\blueprint\PRDHA_HOTEL_Complete_Blueprint_All_Images(1).pdf"
if (Test-Path $pdfPath) {
    $bytes = [System.IO.File]::ReadAllBytes($pdfPath)
    Write-Host "PDF size: $($bytes.Length)"
} else {
    Write-Host "PDF not found at $pdfPath"
}
