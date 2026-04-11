#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"

echo "[1/5] Checking base files"
test -f "$ROOT_DIR/openapi/metriken.yaml"
test -f "$ROOT_DIR/AI_CONTEXT.md"
test -f "$ROOT_DIR/CODEX_HANDOVER.md"

echo "[2/5] Preparing local scripts"
find "$ROOT_DIR" -type f -name "*.sh" -exec chmod +x {} \;

echo "[3/5] Verifying staging structure"
for dir in   "$ROOT_DIR/server/quarkus"   "$ROOT_DIR/server/ktor"   "$ROOT_DIR/server/go"   "$ROOT_DIR/client/angular"   "$ROOT_DIR/client/react"   "$ROOT_DIR/client/react-native"   "$ROOT_DIR/client/kmp"   "$ROOT_DIR/benchmark"
do
  test -d "$dir"
done

echo "[4/5] Reminder"
echo "Copy the existing Quarkus service into server/quarkus before aligning implementation details."
echo "Review openapi/metriken.yaml before generating code."

echo "[5/5] Done"
echo "Next suggested reads:"
echo "  - AI_CONTEXT.md"
echo "  - CODEX_HANDOVER.md"
echo "  - TODO_BY_REPO.md"
echo "  - project-manifest.json"
