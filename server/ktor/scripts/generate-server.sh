#!/usr/bin/env bash
set -euo pipefail
openapi-generator-cli generate   -i openapi/metriken.yaml   -g kotlin-server   -o generated-server
echo "Generated Kotlin server stub in generated-server"
