@echo off
REM Compila e executa o Deyvid Bike Store (Windows).
cd /d "%~dp0"

REM Console em UTF-8 para acentos
chcp 65001 >nul

if not exist ".env" (
  copy ".env.example" ".env" >nul
  echo Arquivo .env criado. Ajuste DB_USER/DB_PASSWORD se necessario.
)

where java >nul 2>nul
if errorlevel 1 (
  echo ERRO: Java JDK 17+ nao encontrado no PATH.
  exit /b 1
)
where mvn >nul 2>nul
if errorlevel 1 (
  echo ERRO: Maven nao encontrado no PATH.
  exit /b 1
)

call mvn -q clean compile || exit /b 1
call mvn -q exec:java
