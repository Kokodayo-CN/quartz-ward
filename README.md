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

## License

MIT
