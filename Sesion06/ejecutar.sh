#!/bin/bash
# Compila y ejecuta un programa de la Sesión 06.
# Uso:  bash ejecutar.sh <actividad1|actividad2|actividad3|ejercicio1|ejercicio2|ejercicio3>
cd "$(dirname "$0")" || exit 1
case "$1" in
  actividad[123]|ejercicio[123]) ;;
  *) echo "Uso: bash ejecutar.sh <actividad1|actividad2|actividad3|ejercicio1|ejercicio2|ejercicio3>"; exit 1 ;;
esac
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name '*.java') || exit 1
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp bin "$1.Main" "${@:2}"
