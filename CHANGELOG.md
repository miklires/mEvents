# Changelog

## 1.2.1 - 2026-12-18

- Reject automatic schedules that could overflow when random jitter is added to the interval.
- Updated the build to the stable Paper 26.3 API.

## 1.2.0 - 2026-10-14

### Added

- Configurable airdrop guard groups with entity type, count, health, and display name controls.
- Random guard positions inside a configurable minimum/maximum radius around each crate.
- Optional guard-gated claiming and localized remaining-guard feedback.
- Optional per-run random event coordinates inside a configured X/Z rectangle.

### Compatibility

- Existing templates remain valid; airdrops without a `guards` list keep their previous behavior.

## 1.1.1 - 2026-10-10

- Added Minecraft 26.3 compatibility and verified the clean build and automated test suite against Paper API 26.3.

## 1.1.0 - 2026-09-01

### Added

- Full English and Russian language files with English defaults.
- Automatic template schedules with initial delay, interval, and bounded jitter.
- Per-template cooldowns, airdrop grace periods, boss minimum damage, and winner limits.
- `/event info`, `/event history`, permission-aware completion, and public API start support.
- Configurable global concurrent-event limit and focused per-template validation reports.

### Fixed

- Prevented commands and API starts from racing database initialization.
- Journaled airdrop and all boss rewards before completing their run.
- Made reward journaling idempotent per player/run and scoped pending reward lookup by template.
- Prevented duplicate concurrent starts, occupied-block replacement, piston/inventory bypasses, and overkill damage inflation.
- Added restart cleanup for orphaned crates and removed H2 `AUTO_SERVER` network mode.

## 1.0.0 - 2026-08-26

- Added supply-drop and vanilla boss event templates.
- Added atomic lifecycle transitions and persistent H2 audit data.
- Added durable command-reward journal and startup reconciliation.
- Added Paper, Purpur and Folia scheduling support.
- Added commands, protections, API and automated tests.
