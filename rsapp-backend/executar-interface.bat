@echo off
echo ========================================
echo Sistema de Reservas de Salas - Interface
echo ========================================
echo.

echo Verificando se a aplicacao Spring Boot esta rodando...
echo.

REM Verificar se a aplicacao esta rodando na porta 8080
curl -s http://localhost:8080/usuarios >nul 2>&1
if %errorlevel% neq 0 (
    echo ERRO: A aplicacao Spring Boot nao esta rodando na porta 8080
    echo.
    echo Para iniciar a aplicacao, execute:
    echo .\mvnw.cmd spring-boot:run
    echo.
    pause
    exit /b 1
)

echo Aplicacao Spring Boot detectada!
echo.

echo Compilando o projeto...
.\mvnw.cmd compile
if %errorlevel% neq 0 (
    echo ERRO: Falha na compilacao
    pause
    exit /b 1
)

echo.
echo Iniciando a interface grafica...
echo.

REM Executar a interface
java -cp "target/classes;target/dependency/*" net.apps.rsapp.gui.SistemaReservasGUI

if %errorlevel% neq 0 (
    echo.
    echo ERRO: Falha ao executar a interface
    echo.
    echo Tentando executar sem dependencias externas...
    java -cp target/classes net.apps.rsapp.gui.SistemaReservasGUI
)

echo.
echo Interface finalizada.
pause
