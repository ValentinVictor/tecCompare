#!/usr/bin/env bash
set -euo pipefail
ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
chmod +x "$ROOT_DIR"/scripts/*.sh 2>/dev/null || true
echo "React Native subproject ready. Next: scripts/generate-client.sh"
