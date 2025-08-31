# Maven Installation Script for Windows
Write-Host "Installing Maven..." -ForegroundColor Green

# Create Maven directory
$mavenDir = "C:\Program Files\Apache\maven"
$mavenVersion = "3.9.6"
$mavenUrl = "https://dlcdn.apache.org/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"
$tempZip = "$env:TEMP\maven.zip"

# Create directory if it doesn't exist
if (!(Test-Path $mavenDir)) {
    New-Item -ItemType Directory -Path $mavenDir -Force
}

Write-Host "Downloading Maven $mavenVersion..." -ForegroundColor Yellow
try {
    # Download Maven
    Invoke-WebRequest -Uri $mavenUrl -OutFile $tempZip -UseBasicParsing
    
    Write-Host "Extracting Maven..." -ForegroundColor Yellow
    # Extract Maven
    Expand-Archive -Path $tempZip -DestinationPath $mavenDir -Force
    
    # Find the extracted folder
    $extractedFolder = Get-ChildItem -Path $mavenDir -Directory | Where-Object { $_.Name -like "apache-maven-*" } | Select-Object -First 1
    
    if ($extractedFolder) {
        $mavenHome = $extractedFolder.FullName
        
        # Add to PATH for current session
        $env:PATH += ";$mavenHome\bin"
        
        # Add to system PATH permanently
        $currentPath = [Environment]::GetEnvironmentVariable("PATH", "User")
        if ($currentPath -notlike "*$mavenHome\bin*") {
            [Environment]::SetEnvironmentVariable("PATH", "$currentPath;$mavenHome\bin", "User")
        }
        
        # Set MAVEN_HOME
        [Environment]::SetEnvironmentVariable("MAVEN_HOME", $mavenHome, "User")
        
        Write-Host "Maven installed successfully!" -ForegroundColor Green
        Write-Host "Maven Home: $mavenHome" -ForegroundColor Cyan
        Write-Host "Please restart your terminal or run 'refreshenv' to use Maven" -ForegroundColor Yellow
        
        # Test Maven
        Write-Host "Testing Maven installation..." -ForegroundColor Yellow
        & "$mavenHome\bin\mvn.cmd" --version
    } else {
        Write-Host "Failed to find extracted Maven folder" -ForegroundColor Red
    }
} catch {
    Write-Host "Error installing Maven: $($_.Exception.Message)" -ForegroundColor Red
} finally {
    # Clean up
    if (Test-Path $tempZip) {
        Remove-Item $tempZip -Force
    }
}
