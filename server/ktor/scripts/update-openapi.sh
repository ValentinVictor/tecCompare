#!/usr/bin/env bash
set -euo pipefail

OPENAPI_REPO_RAW_BASE="https://raw.githubusercontent.com/<ORG>/metriken-openapi"
OPENAPI_TAG="v0.1.0"
OPENAPI_PATH="openapi/metriken.yaml"

mkdir -p openapi
curl -fsSL "${OPENAPI_REPO_RAW_BASE}/${OPENAPI_TAG}/${OPENAPI_PATH}" -o openapi/metriken.yaml

echo "Updated openapi/metriken.yaml from ${OPENAPI_TAG}"
