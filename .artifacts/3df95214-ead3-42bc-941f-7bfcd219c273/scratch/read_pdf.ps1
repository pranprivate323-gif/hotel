$pdfPath = "E:\hotel\.artifacts\blueprint\PRDHA_HOTEL_Complete_Blueprint_All_Images(1).pdf"
try {
    Add-Type -AssemblyName Windows.Data.Pdf
    $file = [Windows.Storage.StorageFile]::GetFileFromPathAsync($pdfPath).GetResults()
    $pdfDoc = [Windows.Data.Pdf.PdfDocument]::LoadFromFileAsync($file).GetResults()
    Write-Host "PDF Pages: $($pdfDoc.PageCount)"
    for ($i = 0; $i -lt $pdfDoc.PageCount; $i++) {
        $page = $pdfDoc.GetPage($i)
        $stream = New-Object Windows.Storage.Streams.InMemoryRandomAccessStream
        $page.RenderToStreamAsync($stream).GetResults()
        Write-Host "Rendered Page $($i+1)"
    }
} catch {
    Write-Host "Error: $_"
}
