#!/bin/bash
# Uso: bash ejecutar.sh <programa>
#   actividad1..actividad4, ejercicio1..ejercicio4, maximo
cd "$(dirname "$0")" || exit 1
case "$1" in
  actividad[1-4]|ejercicio[134]) clase="$1.Main" ;;
  ejercicio2) clase="ejercicio2.PruebaPar" ;;
  maximo) clase="marcoteorico.PruebaMaximo" ;;
  *) echo "Uso: bash ejecutar.sh <actividad1..4 | ejercicio1..4 | maximo>"; exit 1 ;;
esac
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name '*.java') || exit 1
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp bin "$clase"
