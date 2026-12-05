#!/usr/bin/env bash
# Compileaza si ruleaza o etapa.  Exemplu:  bash run.sh Etapa4Demo   |   bash run.sh ZiLaStand
set -e
mkdir -p out
javac -encoding UTF-8 -d out src/lab3/*.java
java -Dstdout.encoding=UTF-8 -cp out lab3."${1:-ZiLaStand}"
