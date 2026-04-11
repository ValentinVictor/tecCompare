#!/usr/bin/env bash
set -euo pipefail
ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
test -f "$ROOT_DIR/../openapi/metriken.yaml" || test -f "$ROOT_DIR/openapi/metriken.yaml" || true
chmod +x "$ROOT_DIR"/scripts/*.sh 2>/dev/null || true
echo "Ktor subproject ready. Next: scripts/generate-server.sh"
