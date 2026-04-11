#!/usr/bin/env bash
set -euo pipefail
rm -rf libs/api/*
openapi-generator-cli generate   -i openapi/metriken.yaml   -g typescript-angular   -o libs/api
echo "Generated Angular client in libs/api"
