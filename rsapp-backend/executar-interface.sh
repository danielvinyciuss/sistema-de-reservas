#!/bin/bash

echo "========================================"
echo "Sistema de Reservas de Salas - Interface"
echo "========================================"
echo

echo "Verificando se a aplicação Spring Boot está rodando..."
echo

# Verificar se a aplicação está rodando na porta 8080
if ! curl -s http://localhost:8080/usuarios > /dev/null 2>&1; then
    echo "ERRO: A aplicação Spring Boot não está rodando na porta 8080"
    echo
    echo "Para iniciar a aplicação, execute:"
    echo "./mvnw spring-boot:run"
    echo
    exit 1
fi

echo "Aplicação Spring Boot detectada!"
echo

echo "Compilando o projeto..."
./mvnw compile
if [ $? -ne 0 ]; then
    echo "ERRO: Falha na compilação"
    exit 1
fi

echo
echo "Iniciando a interface gráfica..."
echo

# Executar a interface
java -cp "target/classes:target/dependency/*" net.apps.rsapp.gui.SistemaReservasGUI

if [ $? -ne 0 ]; then
    echo
    echo "ERRO: Falha ao executar a interface"
    echo
    echo "Tentando executar sem dependências externas..."
    java -cp target/classes net.apps.rsapp.gui.SistemaReservasGUI
fi

echo
echo "Interface finalizada."
