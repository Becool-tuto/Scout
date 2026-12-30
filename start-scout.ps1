param(
    [string]$PgBin = "C:\Users\bfrikha\work\pgsql\bin",
    [string]$PgData = "C:\Users\bfrikha\work\pgdata",
    [string]$JavaHome = "C:\Users\bfrikha\work\jdk-25.0.5.0.2+1",
    [string]$DbName = "Scout",
    [string]$DbUser = "postgres",
    [string]$DbPassword = "postgres",
    [int]$DbPort = 5432,
    [switch]$Clean
)

$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$pgCtl = Join-Path $PgBin "pg_ctl.exe"
$pgIsReady = Join-Path $PgBin "pg_isready.exe"
$psql = Join-Path $PgBin "psql.exe"
$createdb = Join-Path $PgBin "createdb.exe"
$pgLog = Join-Path $PgData "postgres.log"
$mvnw = Join-Path $projectRoot "mvnw.cmd"

# 1. Verify required paths
foreach ($required in @($pgCtl, $pgData, $JavaHome, $mvnw)) {
    if (-not (Test-Path $required)) {
        Write-Error "Required path not found: $required"
        exit 1
    }
}

# 2. Start PostgreSQL if it is not already running
Write-Host "[1/3] Checking PostgreSQL..." -ForegroundColor Cyan
$statusOutput = & $pgCtl -D $PgData status 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "Starting PostgreSQL from $PgData ..." -ForegroundColor Yellow
    & $pgCtl -D $PgData -l $pgLog start
    if ($LASTEXITCODE -ne 0) {
        Write-Error "Failed to start PostgreSQL. Check log: $pgLog"
        exit 1
    }
} else {
    Write-Host "PostgreSQL is already running." -ForegroundColor Green
}

# Wait until PostgreSQL accepts connections
if (Test-Path $pgIsReady) {
    $ready = $false
    for ($i = 0; $i -lt 20; $i++) {
        & $pgIsReady -h localhost -p $DbPort -U $DbUser | Out-Null
        if ($LASTEXITCODE -eq 0) {
            $ready = $true
            break
        }
        Start-Sleep -Milliseconds 500
    }
    if (-not $ready) {
        Write-Error "PostgreSQL did not become ready on localhost:$DbPort. Check log: $pgLog"
        exit 1
    }
}

# 3. Ensure database exists
Write-Host "[2/3] Ensuring database '$DbName' exists..." -ForegroundColor Cyan
$env:PGPASSWORD = $DbPassword
$dbExists = & $psql -h localhost -p $DbPort -U $DbUser -d postgres -tAc "SELECT 1 FROM pg_database WHERE datname = '$DbName';" 2>$null
if ($LASTEXITCODE -eq 0 -and ($dbExists -join "").Trim() -ne "1") {
    Write-Host "Creating database '$DbName'..." -ForegroundColor Yellow
    & $createdb -h localhost -p $DbPort -U $DbUser $DbName
    if ($LASTEXITCODE -ne 0) {
        Write-Error "Failed to create database '$DbName'."
        exit 1
    }
} else {
    Write-Host "Database '$DbName' is ready." -ForegroundColor Green
}

# 4. Launch Spring Boot (back-end + Thymeleaf front-end)
Write-Host "[3/3] Starting Scout (back-end + front-end) with 'local' profile..." -ForegroundColor Cyan
$env:JAVA_HOME = $JavaHome
$env:SPRING_PROFILES_ACTIVE = "local"
$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:$DbPort/$DbName"
$env:SPRING_DATASOURCE_USERNAME = $DbUser
$env:SPRING_DATASOURCE_PASSWORD = $DbPassword
$env:SPRING_JPA_HIBERNATE_DDL_AUTO = "update"

Write-Host ""
Write-Host "Once started, open:" -ForegroundColor Green
Write-Host "  Home    : http://localhost:8080/RegimentEducation"
Write-Host "  About   : http://localhost:8080/RegimentEducation/about"
Write-Host "  Blog    : http://localhost:8080/RegimentEducation/blog"
Write-Host "  Contact : http://localhost:8080/RegimentEducation/contact"
Write-Host "  Manage  : http://localhost:8080/RegimentEducation/admin"
Write-Host ""
Write-Host "Press Ctrl+C to stop the app. Run .\stop-scout.ps1 afterwards to stop PostgreSQL." -ForegroundColor DarkGray
Write-Host ""

Push-Location $projectRoot
try {
    if ($Clean) {
        & $mvnw clean spring-boot:run "-DskipTests"
    } else {
        & $mvnw spring-boot:run "-DskipTests"
    }
} finally {
    Pop-Location
}
