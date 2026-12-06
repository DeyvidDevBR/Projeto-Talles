#!/usr/bin/env bash
# Compila e executa o Deyvid Bike Store (Linux e macOS).
set -euo pipefail
cd "$(dirname "$0")"

[ -f .env ] || { cp .env.example .env; echo "Arquivo .env criado. Ajuste DB_USER/DB_PASSWORD se necessario."; }

command -v java >/dev/null 2>&1 || { echo "ERRO: Java (JDK 17+) nao encontrado." >&2; exit 1; }
command -v mvn  >/dev/null 2>&1 || { echo "ERRO: Maven nao encontrado." >&2; exit 1; }

JAVA_MAJOR="$(java -version 2>&1 | awk -F[\".] '/version/ {print ($2=="1")?$3:$2; exit}')"
if [ "${JAVA_MAJOR:-0}" -lt 17 ]; then
  echo "ERRO: e necessario JDK 17 ou superior (encontrado: ${JAVA_MAJOR:-desconhecido})." >&2
  exit 1
fi

mvn -q clean compile
mvn -q exec:java
