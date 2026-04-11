#!/usr/bin/env bash
set -euo pipefail
openapi-generator-cli generate   -i openapi/metriken.yaml   -g kotlin-multiplatform   -o shared/generated
echo "Generated Kotlin Multiplatform client in shared/generated"
