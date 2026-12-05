#!/usr/bin/env bash
# Compileaza si ruleaza un program.  Exemple:
#   bash run.sh lab4.ZiLaStand   |   bash run.sh lab4.Lab4E1Demo   |   bash run.sh lab3.Etapa4Demo
set -e
mkdir -p out
javac -encoding UTF-8 -d out src/lab3/*.java $(ls src/lab4/*.java 2>/dev/null)
java -Dstdout.encoding=UTF-8 -cp out "${1:-lab4.ZiLaStand}"
