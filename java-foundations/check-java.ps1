# Prints what the lesson needs: a JDK 26 on the PATH and JAVA_HOME pointing at it.
# Usage: powershell -ExecutionPolicy Bypass -File check-java.ps1

$java = Get-Command java -ErrorAction SilentlyContinue
$javac = Get-Command javac -ErrorAction SilentlyContinue

if ($java) { Write-Host "java:      $($java.Source)" } else { Write-Host "java:      MISSING" }
if ($javac) { Write-Host "javac:     $($javac.Source)" } else { Write-Host "javac:     MISSING" }
if ($env:JAVA_HOME) { Write-Host "JAVA_HOME: $env:JAVA_HOME" } else { Write-Host "JAVA_HOME: not set" }
Write-Host

java -version 2>&1 | Select-Object -First 1
javac -version
