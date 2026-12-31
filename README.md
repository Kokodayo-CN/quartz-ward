<p align="center">
  <img src="logo.png" alt="Quartz Ward Logo" width="180" />
</p>

<h1 align="center">Quartz Ward</h1>

<p align="center">
  A Minecraft Forge <strong>1.20.1</strong> mod that makes quartz and smooth quartz blocks prevent mobs from spawning within a configurable radius.
</p>

## Features

- **Prevents mob spawns near quartz:** Uses Forge's `MobSpawnEvent.PositionCheck` to deny spawns within a configurable radius of any matching block.
- **Fast chunk-section lookup:** Only inspects already-loaded chunks and uses `LevelChunkSection.maybeHas(...)` to skip entire `16×16×16` sections that contain no quartz blocks.
- **Tag-based block matching:** Controlled by `data/quartzward/tags/blocks/spawn_blocking_quartz.json`, so you can easily add or remove modded quartz blocks with a datapack.
- **In-game tooltip:** Displays the active spawn-blocking radius on matching quartz blocks.
- **Configurable:** Adjust distance, shape (sphere vs. cube), hostile-only mode, and blocked `MobSpawnType` entries in `config/quartzward-common.toml`.

## Default Covered Blocks

- `minecraft:quartz_block`
- `minecraft:smooth_quartz`
- `minecraft:quartz_pillar`
- `minecraft:chiseled_quartz_block`
- `minecraft:quartz_bricks`
- `minecraft:quartz_slab`
- `minecraft:smooth_quartz_slab`
- `minecraft:quartz_stairs`
- `minecraft:smooth_quartz_stairs`

## Configuration

After launching Minecraft once with the mod installed, edit `config/quartzward-common.toml`:

| Option | Default | Description |
| :--- | :---: | :--- |
| `radius` | `16` | Distance in blocks (`1`–`64`) around matching quartz blocks where mobs cannot spawn. |
| `useSphericalDistance` | `true` | `true` for a Euclidean sphere; `false` for a cube region. |
| `blockHostileOnly` | `false` | Set to `true` to block only hostile monsters (`MobCategory.MONSTER`). |
| `blockedSpawnTypes` | `NATURAL`, `CHUNK_GENERATION`, `PATROL`, `REINFORCEMENT`, `STRUCTURE`, `SPAWNER` | List of `MobSpawnType` values to block near quartz blocks. |

## Building from Source

### Prerequisites

- **JDK 17** (e.g., [Eclipse Temurin JDK 17](https://adoptium.net/temurin/releases/?version=17)) — Java 21+ is not compatible with ForgeGradle 6.
- **Forge 1.20.1 MDK (`47.3.0`)** from [files.minecraftforge.net](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html) (for the `gradle/`, `gradlew`, and `gradlew.bat` wrapper files).
- **Gradle 8.x** (ForgeGradle 6 does not support Gradle 9.0+).

### Steps

1. Clone this repository and copy `gradle/`, `gradlew`, and `gradlew.bat` from the Forge 1.20.1 MDK (`47.3.0`) into the repository root.
2. *(Optional — if `services.gradle.org` is slow or blocked)* Download `gradle-8.8-bin.zip`, place it in the project root, and update `gradle/wrapper/gradle-wrapper.properties` using forward slashes:
   ```properties
   distributionUrl=file\:///C:/path/to/quartz-ward/gradle-8.8-bin.zip
   ```
3. Run the build:
   ```bash
   # Windows
   gradlew.bat build

   # macOS / Linux
   chmod +x gradlew
   ./gradlew build
   ```
   *(The first run downloads Minecraft 1.20.1, mappings, and Forge dependencies and typically takes 5–15 minutes.)*
4. Copy the compiled JAR from `build/libs/quartzward-1.0.0.jar` into your Minecraft Forge 1.20.1 `mods/` folder.

## License

MIT
