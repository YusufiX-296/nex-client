# NEX Client 1.0.0

Client-side Fabric starter for Minecraft Java Edition 1.21.11 and Java 21.

## Implemented in this source

- Right Shift opens the NEX ClickGUI.
- Dark interface with animated RGB accent strip.
- Category navigation and module-name filtering.
- Click-to-toggle module catalogue.
- Fullbright changes the local gamma setting while enabled and restores the previous value when disabled.

## Important feature status

The HUD entries and other module names are currently UI toggles/catalogue entries only. They are not implemented gameplay features yet. This build intentionally excludes combat assistance, automated attacks, anti-cheat evasion, X-ray, entity ESP and tracers. Do not treat unimplemented toggles as functional.

## Build on Windows

1. Install a Java 21 JDK.
2. Extract the project.
3. Keep an internet connection available for the first build.
4. Double-click `BUILD.bat`, or run `gradlew.bat clean build`.
5. The expected output is `build/libs/NEX-Client-1.0.0.jar`.

The wrapper scripts bootstrap Gradle 8.14.3 into the user's cache; they do not bundle a Gradle wrapper JAR. Fabric Loom and Minecraft dependencies are downloaded by Gradle on first build.

Install Fabric Loader for Minecraft 1.21.11 and place the resulting mod JAR into the `.minecraft/mods` directory. Use a matching Fabric API release if required by the runtime dependencies.

## Environment

- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.18.1
- Fabric API: 0.141.1+1.21.11
- Fabric Loom: 1.14-SNAPSHOT

A successful build and in-game runtime test must be performed on a machine with network access. This environment currently has no DNS/network access, so the JAR cannot be compiled or verified here.
