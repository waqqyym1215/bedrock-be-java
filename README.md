# Bedrock-Be-Java
**Plugin name:** Bedrock-Be-Java
**Combat style:** Java 1.9+ (cooldown-based combat)

This project is a Bukkit/Paper plugin that attempts to make Bedrock players behave more like Java players when connected via Geyser+Floodgate.

## Features included
- Attack cooldown scaling to bring Bedrock attack timing in line with Java 1.9+
- Reach limiting to prevent long-range hits from Bedrock
- Knockback adjustments
- Critical hit handling
- Shield damage reduction tuning
- Resource pack placeholders and conversion guidance (Java -> Bedrock)

## How to use (GitHub Actions build)
1. Create a new GitHub repository (public or private).
2. Upload the contents of this folder to the repo root.
3. Commit and push; GitHub Actions will automatically run the workflow to build the plugin JAR.
4. When Actions completes, download the artifact named **Bedrock-Be-Java-jar** from the successful workflow run (Actions → Artifacts).

## Local build (optional)
- Requires Java 17 and Maven:
```
mvn package
```
The jar will be at `target/Bedrock-Be-Java-1.0.0.jar`

## Resource packs
- Place a Java resource pack `.zip` in `resourcepack/java/` named e.g. `java-pack.zip` (this is optional — plugin works without it).
- Convert to Bedrock format using Geyser's resource pack translator or a community tool and place converted pack in Geyser's `resource_packs` folder.

## Notes & limitations
Java <-> Bedrock differences mean exact parity isn't always possible. This plugin tries to get close via server-side enforcement and resource pack visuals for Bedrock users.
