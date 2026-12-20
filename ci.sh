#!/usr/bin/env bash
# Локальна та CI-збірка для Linux/macOS: verify (компіляція + тести + jar) -> запуск програми
set -euo pipefail
cd "$(dirname "$0")"
mvn -B -ntp verify
java -jar target/hello.jar
