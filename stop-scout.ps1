param(
    [string]$PgBin = "C:\Users\bfrikha\work\pgsql\bin",
    [string]$PgData = "C:\Users\bfrikha\work\pgdata"
)

$ErrorActionPreference = "Stop"
$pgCtl = Join-Path $PgBin "pg_ctl.exe"

if (-not (Test-Path $pgCtl)) {
    Write-Error "pg_ctl.exe not found at: $pgCtl"
    exit 1
}

& $pgCtl -D $PgData status 2>&1 | Out-Null
if ($LASTEXITCODE -eq 0) {
    Write-Host "Stopping PostgreSQL..." -ForegroundColor Yellow
    & $pgCtl -D $PgData stop
    if ($LASTEXITCODE -eq 0) {
        Write-Host "PostgreSQL stopped." -ForegroundColor Green
    }
} else {
    Write-Host "PostgreSQL is not running." -ForegroundColor DarkGray
}
