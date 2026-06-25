$ErrorActionPreference = "Stop"
$root = "d:\edge\85230132邢翻翻第十三次\st85230132vb"
$extensions = @("*.java","*.xml","*.yml","*.properties","*.md","*.ps1","*.iml","*.lst")

$files = Get-ChildItem -Path $root -Recurse -Include $extensions | Where-Object {
    $_.FullName -notmatch '\\target\\' -and
    $_.FullName -notmatch '\\dist\\' -and
    $_.FullName -notmatch '\\node_modules\\' -and
    $_.FullName -notmatch '\\.deep-copilot\\'
}

foreach ($f in $files) {
    $content = Get-Content $f.FullName -Raw -Encoding UTF8
    if ($content -match '85230132') {
        $newContent = $content -replace '85230132','85230132'
        Set-Content $f.FullName -Value $newContent -Encoding UTF8 -NoNewline
        Write-Host "OK: $($f.Name)"
    }
}
Write-Host "DONE"
