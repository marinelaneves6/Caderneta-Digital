#!/usr/bin/env bash
# Compila a base e todas as histórias para a pasta modulos/.
set -e
cd "$(dirname "$0")"
rm -rf modulos && mkdir -p modulos
javac -d modulos $(find . -path '*/src/*.java')
echo "Compilado para modulos/. Executar: java -cp modulos Main"
