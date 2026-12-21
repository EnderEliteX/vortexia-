# Vortexia Optimizer 0.2.0 - Powered by VORTEXIA DEVELOPMENT

STATUS: source only. NOT yet compiled or tested. No benchmarks.

## Build
- GitHub: upload these files to a repo (keep the .github folder), open Actions, run "build", download the artifact.
- PC: install JDK 21 and Gradle 9.2.1, then run `gradle build`. JAR is in build/libs.

## Install
Fabric Loader for 1.21.11 + Fabric API, put the JAR in mods/. Press O in game.

## Done in this phase (untested)
Config, profiles, HUD (FPS, average, 1% low, frame time, RAM), settings screen,
optional far dropped-item culling (off in Balanced and Graphics).

Added in 0.2.0 (untested): per-tick particle limit, background chunk update toggle.

## Not done
Occlusion, chunk meshing, block entity and weather optimizations, frame pacing,
memory work, bottleneck detection, compatibility tests, benchmarks.
Sodium and Lithium already cover much of this; use them alongside.
