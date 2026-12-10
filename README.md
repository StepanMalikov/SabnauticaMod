# BEHIND YOU

A Fabric horror mod for **Minecraft 26.3**. The Double is a harmless stalker: it follows, watches, and vanishes. It never attacks or deals damage.

## Features

- After a player places enough blocks in a tall, spread-out pattern resembling house walls, the Double can begin following them.
- It walks close behind the player and breathes. Looking directly at it triggers a short fullscreen scare and a scream sound.
- The first scare awards one rare, one-use Summoning Staff. Right-clicking another nearby player with it summons the Double behind that player; the staff is consumed.
- When a player starts sleeping, there is a 20% chance for the Double to appear in front of the bed. It disappears when the player wakes or the sleep ends.
- At night, the Double may appear outside a nearby glass window. It vanishes when the player looks directly at it.
- The Double is invulnerable and does not attack, damage, or obstruct players.

## Build

- Minecraft: 26.3
- Fabric Loader: 0.20.1+
- Fabric API: 0.169.0+26.3
- Java: 25+
- Gradle: 9.8.2

Run `gradlew.bat build` on Windows or `./gradlew build` on macOS/Linux. The jar is created in `build/libs/`.

## Compatibility notes

The mod uses a registered vanilla humanoid entity renderer and the normal HUD texture pipeline. It does not modify chunk rendering, shader passes, Sodium internals, or Distant Horizons internals. That design avoids hard dependencies on those mods. Actual compatibility still depends on the exact versions in a modpack and should be confirmed in-game.
