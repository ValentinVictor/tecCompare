#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
OUT_DIR="${1:-$ROOT_DIR/_repos}"

mkdir -p "$OUT_DIR"

copy_tree() {
  local src="$1"
  local dst="$2"
  rm -rf "$dst"
  mkdir -p "$dst"
  cp -R "$src"/. "$dst"/
}

copy_common_openapi() {
  local dst="$1"
  mkdir -p "$dst/openapi"
  cp "$ROOT_DIR/openapi/metriken.yaml" "$dst/openapi/metriken.yaml"
}

echo "Creating split repositories under: $OUT_DIR"

mkdir -p "$OUT_DIR/metriken-openapi"
copy_tree "$ROOT_DIR/openapi" "$OUT_DIR/metriken-openapi/openapi"
mkdir -p "$OUT_DIR/metriken-openapi/docs"
cp "$ROOT_DIR/docs/architecture.adoc" "$OUT_DIR/metriken-openapi/docs/"
cp "$ROOT_DIR/README.md" "$OUT_DIR/metriken-openapi/README.md"

mkdir -p "$OUT_DIR/metriken-server-quarkus"
copy_tree "$ROOT_DIR/server/quarkus" "$OUT_DIR/metriken-server-quarkus"
copy_common_openapi "$OUT_DIR/metriken-server-quarkus"

mkdir -p "$OUT_DIR/metriken-server-ktor"
copy_tree "$ROOT_DIR/server/ktor" "$OUT_DIR/metriken-server-ktor"
copy_common_openapi "$OUT_DIR/metriken-server-ktor"

mkdir -p "$OUT_DIR/metriken-server-go"
copy_tree "$ROOT_DIR/server/go" "$OUT_DIR/metriken-server-go"
copy_common_openapi "$OUT_DIR/metriken-server-go"

mkdir -p "$OUT_DIR/metriken-client-angular"
copy_tree "$ROOT_DIR/client/angular" "$OUT_DIR/metriken-client-angular"
copy_common_openapi "$OUT_DIR/metriken-client-angular"

mkdir -p "$OUT_DIR/metriken-client-react"
copy_tree "$ROOT_DIR/client/react" "$OUT_DIR/metriken-client-react"
copy_common_openapi "$OUT_DIR/metriken-client-react"

mkdir -p "$OUT_DIR/metriken-client-react-native"
copy_tree "$ROOT_DIR/client/react-native" "$OUT_DIR/metriken-client-react-native"
copy_common_openapi "$OUT_DIR/metriken-client-react-native"

mkdir -p "$OUT_DIR/metriken-client-kmp"
copy_tree "$ROOT_DIR/client/kmp" "$OUT_DIR/metriken-client-kmp"
copy_common_openapi "$OUT_DIR/metriken-client-kmp"

mkdir -p "$OUT_DIR/metriken-benchmark"
copy_tree "$ROOT_DIR/benchmark" "$OUT_DIR/metriken-benchmark"
copy_common_openapi "$OUT_DIR/metriken-benchmark"

for repo in "$OUT_DIR"/*; do
  cp "$ROOT_DIR/AI_CONTEXT.md" "$repo/" || true
  cp "$ROOT_DIR/CODEX_HANDOVER.md" "$repo/" || true
  cp "$ROOT_DIR/TODO_BY_REPO.md" "$repo/" || true
  cp "$ROOT_DIR/project-manifest.json" "$repo/" || true
done

echo "Done."
