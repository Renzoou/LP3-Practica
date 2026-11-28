#!/bin/bash
# Uso: bash ejecutar.sh NombreDelPrograma   (macOS / Linux)
cd "$(dirname "$0")" || exit 1
if [ -z "$1" ]; then
  echo "Escriba el programa: OperacionesCRUD, EjemploPreparedStatement, EjemploTransacciones o MenuProductos"
  exit 1
fi
mkdir -p lib out
bajar() {
  local archivo="lib/$(basename "$1")"
  [ -s "$archivo" ] && return
  echo "Descargando $(basename "$1")..."
  curl -fsSL "https://repo1.maven.org/maven2/$1" -o "$archivo" || { rm -f "$archivo"; echo "No se pudo descargar. Revise su internet."; exit 1; }
}
bajar org/xerial/sqlite-jdbc/3.42.0.0/sqlite-jdbc-3.42.0.0.jar
bajar org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar
bajar org/slf4j/slf4j-nop/1.7.36/slf4j-nop-1.7.36.jar
javac -encoding UTF-8 -d out ./*.java || exit 1
java --enable-native-access=ALL-UNNAMED -cp "out:lib/*" "$1"
