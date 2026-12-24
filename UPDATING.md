# Moving to a new Minecraft version

You need Java 25 or newer to run the build. The mod itself targets the version in `java_version`.

1. Commit, then make a branch named after the new version, such as `fabric-1.21.11`.
2. In `gradle.properties`, change `minecraft_version`, `loader_version`, `fabric_api_version` and `loom_version` to the
   numbers on <https://fabricmc.net/develop>. If Loom asks for a newer Gradle, change the version in
   `gradle/wrapper/gradle-wrapper.properties`. Raise `java_version` if Minecraft needs a newer Java.
3. Run `./gradlew :fabric:compileJava` and fix what no longer compiles. The Fabric blog post for each version lists the changes.
   Minecraft 26.1 and later are not obfuscated, so for those also change the plugin in `fabric/build.gradle` from
   `net.fabricmc.fabric-loom-remap` to `net.fabricmc.fabric-loom`, remove the `mappings` line and
   turn `modImplementation` into `implementation`.
4. Run `./gradlew :fabric:runDatagen` to rewrite the recipes, loot tables, tags and item definitions.
5. Run `./gradlew build :fabric:runClientGameTest`. That builds the mod and runs the game tests: one set on a server, one in a real client (put `xvfb-run` in front on a machine without a screen).
   Look at the pictures in `fabric/build/run/clientGameTest/screenshots`.
6. The mod is `fabric/build/libs/simplylight-fabric-<minecraft>-<version>.jar`.

**Never rename a block id.** Worlds store the ids, so a renamed block disappears from every place it was built.
The tests check for this. The ids match the original mod, so a world can move to an official release if there is one.

Where things are:

- `common/` holds the blocks, items, editor screen and textures, in the original mod's layout.
- `fabric/` holds what is specific to Fabric: startup, networking, generated data, block states and models.
- `fabric/src/gametest/` holds the tests.
