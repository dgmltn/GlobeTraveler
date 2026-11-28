# GlobeTraveler

A Kotlin Multiplatform app (Android + iOS) for keeping track of US states. Which states, and
why, is up to you: the ones you've visited, the license plates you've spotted on a road trip, or
anything else you can count state by state.

The whole interface is a pannable, zoomable map: tap a state to mark it (it fills in with the
map's color), long-press it to add a date and notes. Each thing you track is its own named map
with its own marks, notes and color. The counter at the top shows how many states are marked and
switches between maps. A new install starts with one map called "Visited". Data stays on-device.

Maps are data-driven "map packs" (region descriptor + GeoJSON), so future maps —
counties in a state, countries of the world — are new data files, not new code.

<img src="resources/screenshots/device-2026-08-26-184335.png" width="300" alt="GlobeTraveler map screen showing marked US states highlighted in blue">

## Build & run

**Android**

```
./gradlew :app-android:installDebug
```

**iOS**

```
cd app-ios
xcodegen
xcodebuild -project GlobeTraveler.xcodeproj -scheme GlobeTraveler \
  -destination 'platform=iOS Simulator,name=iPhone 16 Pro' build
```

**Tests**

```
./gradlew :domain:jvmTest :data:jvmTest :map:testDebugUnitTest
```

## Map data

Bundled from US Census 2010 cartographic boundaries (public domain). Regenerate with
`python3 scripts/build-mappack.py` — see `resources/geodata/README.md`.

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md). Design spec and implementation plan live in
`docs/superpowers/`.

## Releases

See [RELEASES.md](RELEASES.md) for making a release.

## License

GlobeTraveler is open source under the [Apache License 2.0](LICENSE).
