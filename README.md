# Metriken
_Status :_ **develop** &emsp; _vom :_ 11.04.26 &emsp; _version :_ **n.n** (12.04.26) &emsp; [GitHub](https://github.com/ValentinVictor/tecCompare) vv &emsp; &emsp; _to :_ SLDC

Generische Ausgangsstruktur für einen Technologievergleich rund um einen Metriken-Service.

## Ziel
Dieses Verzeichnis ist als **Staging-Struktur** gedacht. Daraus können später einzelne Git-Repositories erzeugt werden:

- `metriken-openapi`
- `metriken-server-quarkus`
- `metriken-server-ktor`
- `metriken-server-go`
- `metriken-client-angular`
- `metriken-client-react`
- `metriken-client-react-native`
- `metriken-client-kmp`
- `metriken-benchmark`

## Sofortstart
1. `scripts/bootstrap.sh`
2. Quarkus-Service nach `server/quarkus` kopieren
3. `AI_CONTEXT.md`, `CODEX_HANDOVER.md`, `TODO_BY_REPO.md` lesen
4. OpenAPI in `openapi/metriken.yaml` prüfen
5. Bei Bedarf `scripts/split-to-repos.sh` verwenden

## Für Coding-Agenten
Die wichtigsten Dateien für den Einstieg:
- `AGENT_START_PROMPT.md`
- `AI_CONTEXT.md`
- `CODEX_HANDOVER.md`
- `Codex-first-task-list.md`
- `TODO_BY_REPO.md`
- `project-manifest.json`

old one
Technologievergleich
Anhand einer API und einer Datenbank (und einem Schema) soll ein Vergleich verschiedener Technologien durchgeführt werden
einen Client auf Basis Angular
einen Client auf Basis von KMP
einen Client auf Basis von React / React native

und eine Reimplementierung
mit ktor
mit GO