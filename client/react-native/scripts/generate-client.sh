#!/usr/bin/env bash
set -euo pipefail
rm -rf src/api/*
openapi-generator-cli generate   -i openapi/metriken.yaml   -g typescript-fetch   -o src/api   --additional-properties=supportsES6=true,typescriptThreePlus=true
echo "Generated React Native TypeScript client in src/api"
