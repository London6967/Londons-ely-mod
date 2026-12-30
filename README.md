# Londons Ely Mod

Client-side Elytra customization and item protection for Minecraft Java 1.21.11.
Press **J** by default to open the settings.

![Londons Ely icon](src/main/resources/assets/londonsely/icon.png)

| Module | What it does |
| --- | --- |
| Wings | Pick from 32 wing styles and adjust colors, size and animation. |
| Rockets | Choose from 32 rocket styles and customize particle effects. |
| Item lock | Protect selected items from accidental drops. |
| Armor stand | Limit unintended interactions with armor stands. |
| Escape | Add confirmation to selected menu actions. |
| Ender chest | Require a second click or prevent opening while gliding. |

Check your server's rules before using interaction guards.

## Project status

Recovered from Londons Ely Mod 1.3.0+1.21.11 using Vineflower. The source
and build configuration are reconstructed. No original Git history is included.
The 38 standalone core files compiled with Java 21. The geometry check passed
256 cases. The full Fabric build and client behavior still need verification.

## Development

Use JDK 21 and Gradle 9.2.1. Run `gradle build` from the directory containing
`settings.gradle`. The initial build needs network access. Successful builds
write to `build/libs/`. Use `gradle runClient` to test in a separate development
instance. Check all six modules before publishing a release.

The GitHub Actions workflow runs the core check and then attempts the Fabric
build. See the **Actions** tab for logs. It does not publish releases.

### Recovery notes

- The source still uses Fabric intermediary names such as `class_310`.
  The build generates a local Tiny mapping file with matching development names.
  It does not include Minecraft binaries.
- Restored the intermediate Object casts in mixins and gave two overlapping
  switch variables distinct names in Emitter.
- The build dependency versions are reconstruction choices. The Java source
  and resources target Minecraft 1.21.11. Fabric API is required, Mod Menu is optional.
- The standalone smoke test is in `tools/CoreCheck.java`. It checks that each
  wing mesh has vertices and finite values. It cannot verify rendering in game.

## Licensing

The original JAR declares All Rights Reserved. No open-source license has
been granted by this recovery. The bundled Schibsted Grotesk fonts retain
their [SIL Open Font License](src/main/resources/assets/londonsely/licenses/schibsted-grotesk-OFL.txt).
