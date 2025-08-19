# Email Sorter MVP (Java) - PowerShell Runner
Write-Host "Email Sorter MVP (Java) - Running with sample emails..." -ForegroundColor Green
Write-Host ""

# Check if Java is available
if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    Write-Host "ERROR: Java not found. Please install Java 8+ first." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Check if JAR file exists, if not try to build it
if (-not (Test-Path "email-sorter.jar")) {
    Write-Host "JAR file not found. Building project..." -ForegroundColor Yellow
    & .\build.bat
    if ($LASTEXITCODE -ne 0) {
        Write-Host "ERROR: Build failed!" -ForegroundColor Red
        Read-Host "Press Enter to exit"
        exit 1
    }
}

# Check if sample_emails folder exists
if (-not (Test-Path "sample_emails")) {
    Write-Host "ERROR: sample_emails folder not found!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Run the email sorter
Write-Host "Starting email sorting process..." -ForegroundColor Cyan
java -jar email-sorter.jar sample_emails

Write-Host ""
Write-Host "Script completed. Press Enter to exit..." -ForegroundColor Green
Read-Host
