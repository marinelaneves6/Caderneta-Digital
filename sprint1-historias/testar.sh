#!/usr/bin/env bash
# Compila e corre todos os testes Java (base e histórias).
set -e
cd "$(dirname "$0")"
rm -rf testes && mkdir -p testes
javac -d testes $(find . -path '*/src/*.java') $(find . -path '*/test/*.java')
falhas=0
for ficheiro in $(find . -path '*/test/*.java' | sort); do
    nome=$(basename "$ficheiro" .java)
    echo "== $nome =="
    java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp testes "$nome" || falhas=1
done
exit $falhas
