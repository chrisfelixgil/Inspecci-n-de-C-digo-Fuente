# Ejecutar Aplicacion1JavaFX con JDK 8 y PostgreSQL local
# Requisitos: base de datos "ventas" restaurada; contraseña en DBConnection.java

$ErrorActionPreference = "Stop"

$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
$env:Path      = "$env:JAVA_HOME\bin;$env:Path"

$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $Root

$Libs = @(
    "librerias\postgresql-42.7.7.jar"
    "librerias\commons-codec-1.7.jar"
) -join ";"

Write-Host "Java:" -ForegroundColor Cyan
java -version

New-Item -ItemType Directory -Force -Path "build\classes\screensframework" | Out-Null

Write-Host "`nCompilando..." -ForegroundColor Cyan
$javaFiles = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp $Libs -d build\classes -sourcepath src $javaFiles
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Copy-Item src\screensframework\*.fxml build\classes\screensframework\ -Force

Write-Host "Iniciando aplicacion (Login)..." -ForegroundColor Green
Write-Host "BD: localhost:5432/ventas | usuario: postgres" -ForegroundColor DarkGray
java -cp "build\classes;$Libs" screensframework.ScreensFramework
