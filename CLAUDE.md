# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Minesweeper (campo minado) game implemented in Java 21 using Gradle.

## Build & Test Commands

- **Build:** `./gradlew build`
- **Run tests:** `./gradlew test`
- **Run a single test class:** `./gradlew test --tests tests.FieldTest`
- **Run a single test method:** `./gradlew test --tests tests.FieldTest.testNeighborRight`

## Architecture

- **Source layout is non-standard** — uses `src/` and `tests/` directly (not `src/main/java` / `src/test/java`). Configured via `sourceSets` in `build.gradle`.
- **model/Field** — core game cell with row/column position, mine/open/marked state, neighbor tracking, and recursive-open logic. Opening a field with no neighboring mines cascades to open all neighbors.
- **model/Board** — game board (currently a stub).
- **exception/ExplosionException** — unchecked exception thrown when a mined field is opened.
- Tests use JUnit 5 (Jupiter).

## Key Design Details

- Neighbor detection (`Field.isNeighbor`) accepts orthogonal (delta=1) and diagonal (delta=2) adjacency.
- `Field.openField()` is `protected` — intended to be called through the Board, not directly by external code.
- `ExplosionException` is a `RuntimeException` used for game flow control when a mine is hit.