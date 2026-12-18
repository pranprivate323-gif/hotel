$lines = Get-Content "E:\hotel\.artifacts\blueprint\extracted_text.txt"
$filtered = foreach ($l in $lines) {
    if ($l -match '^[a-zA-Z0-9\s\-_.,!?@:\/]+$' -and $l.Length -gt 3) {
        $l
    }
}
$filtered | Select-Object -Unique | Select-Object -First 100
