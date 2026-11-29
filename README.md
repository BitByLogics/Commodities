<div align="center">

# Commodities

A simple plugin with essential player and staff commands. All messages are configurable.

</div>

---

## Features

- Change game modes and toggle god mode
- Open and edit player inventories and ender chests
- Repair the item in your hand
- Teleport requests with a configurable lifetime
- Trash menu that deletes whatever you put in it

---

## Requirements

- Minecraft 26.3 (Spigot, Paper, or a compatible fork)
- Java 25+

---

## Installation

1. Download the latest version from [GitHub](https://github.com/BitByLogics/Commodities/releases).
2. Place the `.jar` file in your server's `plugins/` folder.
3. Restart your server.

---

## Commands

| Command                     | Description                         | Permission                                            |
|-----------------------------|-------------------------------------|-------------------------------------------------------|
| `/gamemode <type> [player]` | Set a player's game mode            | `commodities.gamemode`, `commodities.gamemode.others` |
| `/god [player]`             | Toggle god mode                     | `commodities.god`, `commodities.god.others`           |
| `/openinv <player>`         | Open and edit a player's inventory  | `commodities.openinv`                                 |
| `/enderchest [player]`      | Open a player's ender chest         | `commodities.enderchest`, `commodities.enderchest.others` |
| `/fix`                      | Repair the item in your hand        | `commodities.fix`                                     |
| `/tpa <player>`             | Send a teleport request             | `commodities.tpa`                                     |
| `/tpaccept [player]`        | Accept a teleport request           | `commodities.tpaccept`                                |
| `/tpdeny [player]`          | Deny a teleport request             | `commodities.tpdeny`                                  |
| `/trash`                    | Open the trash menu                 | `commodities.trash`                                   |
| `/commodities reload`       | Reload the configuration            | `commodities.reload`                                  |

`<>` is required and `[]` is optional. If no player is given, the command uses the sender. `/tpa`, `/tpaccept`, `/tpdeny`, and `/trash` are available to everyone by default.

---

## Configuration

`config.yml` holds the teleport request lifetime and `messages.yml` holds every message.

```yaml
Tpa-Lifetime-Seconds: 50
```
