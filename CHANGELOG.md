# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [v26.3.4-mc26.3.x] - 2026-12-21

### Fixed

- Fix the No Bones About It advancement not unlocking

## [v26.3.3-mc26.3.x] - 2026-12-06

### Fixed

- Right-clicking a creeper minion egg that is already stacked on the player's head no longer crashes the game

## [v26.3.2-mc26.3.x] - 2026-12-06

### Fixed

- Fix a crash on the Fabulous graphics setting caused by the `energy_swirl` render type not registering its OIT pipelines

## [v26.3.1-mc26.3.x] - 2026-10-07

### Fixed

- Fix knockback velocity not being synced when a mutant monster blocks an attack with an item

## [v26.3.0-mc26.3.x] - 2026-10-06

### Added

- Add `turns_into_dirt` block tag controlling which blocks seismic waves convert into dirt, replacing the previous
  hardcoded list of blocks

### Changed

- Update to Minecraft 26.3.x
- Chemical X is brewed from a Thick splash potion and a mutant item again instead of being crafted
- Refactor and correct all entity models against the original 1.7.10 mod

### Fixed

- Fix mutant zombie death animation flickering
