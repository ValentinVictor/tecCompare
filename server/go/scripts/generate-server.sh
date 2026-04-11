#!/usr/bin/env bash
set -euo pipefail
openapi-generator-cli generate   -i openapi/metriken.yaml   -g go-gin-server   -o generated-server
echo "Generated Go Gin server stub in generated-server"
