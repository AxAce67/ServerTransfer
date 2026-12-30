<div align="center">

<img src=".github/icon.png" width="96" height="96" alt="">

# ServerTransfer

Moves players to other servers from a menu, without a proxy (Minecraft plugin, Paper / Purpur)

[![build](https://img.shields.io/github/actions/workflow/status/AxAce67/ServerTransfer/ci.yml?branch=main&label=build)](https://github.com/AxAce67/ServerTransfer/actions/workflows/ci.yml) [![release](https://img.shields.io/github/v/release/AxAce67/ServerTransfer?include_prereleases&label=release)](https://github.com/AxAce67/ServerTransfer/releases) [![license](https://img.shields.io/github/license/AxAce67/ServerTransfer)](LICENSE)<br>
![Minecraft](https://img.shields.io/badge/Minecraft-1.20.5%E2%80%9326.3-62B47A) ![server](https://img.shields.io/badge/server-Paper%20%7C%20Purpur-1E88E5) ![Java](https://img.shields.io/badge/Java-21%2B-E76F00)

**English** | [日本語](README.ja.md)

</div>

Download: [CraftShelf](https://shelf.aki.sh/en/p/servertransfer) · [GitHub Releases](https://github.com/AxAce67/ServerTransfer/releases)

Open `/st` and choose a destination to switch servers. ServerTransfer uses the transfer feature in Minecraft 1.20.5 and later, so you can run it without BungeeCord or Velocity.

<img src=".github/images/en/menu.jpg" width="100%" alt="The server menu">

## Features

- The menu shows whether each server is online and how many players it has. `/st list` also shows the ping
- A 3-second countdown runs before the move. Moving or taking damage cancels it
- Players are not sent to a server that does not answer
- `/st <server>` moves you without the menu. `/st send` works from NPCs and command blocks too
- Add, remove and arrange servers in the game
- An item in the hotbar can open the menu (off by default)
- Give a server a permission, and players without it do not see it in the menu

## Getting started

**Every server that players are sent to needs `accepts-transfers=true` in `server.properties`.** Without it they are disconnected with an error. The server with this plugin does not need it.

1. Put the jar in `plugins/` and start the server.
2. Hold the item you want as the icon and type, for example, `/st add lobby lobby.example.com`. Write `host:port` if you need a port.
3. Open the menu with `/st`. Arrange it with `/st edit`. Change names and descriptions in `plugins/ServerTransfer/config.yml`, then run `/st reload`.

Players join the other server as a new connection, so their items and position are the ones they have there.

### Test the countdown

With the default settings, walk onto another block or jump during the three-second countdown to stay on the current server. Set `transfer.countdown-seconds` to `0` for immediate transfers.

![Test the countdown](docs/images/cancel-en.gif)

### Travel to the village server

Open `/st` and choose the online server called `Village`. With the default countdown, stand still for three seconds to transfer. You can also check destinations and player counts with `/st list`.

The recording uses two local Paper servers. We moved the camera above the village after connecting. The destination server determines where you arrive.

<details>
<summary>Watch · Travel to the village server</summary>

![Selecting the emerald and waiting three seconds to join a second server](docs/images/travel-en.gif)

</details>

### Test the lobby entry

1. Use `/st list` to check whether the server registered as `lobby` responds.
2. Run `/st lobby` and stay still until the countdown finishes.
3. If the lobby appears online but the transfer disconnects you, check `accepts-transfers=true` in the lobby’s `server.properties`.

## Commands and permissions

`/st` is short for `/servertransfer`.

| Command | Permission | |
|---|---|---|
| `/st` | `servertransfer.use` | Open the menu |
| `/st <server>` | `servertransfer.use` | Move to a server |
| `/st list` | `servertransfer.use` | Servers with status; click a line to join |
| `/st send <player\|@a> <server>` | `servertransfer.admin` | Send players (no countdown) |
| `/st add <id> <address> [slot]` | `servertransfer.admin` | Add a server; the icon is the item in your hand |
| `/st remove <server>` | `servertransfer.admin` | Remove a server |
| `/st edit [rows]` | `servertransfer.admin` | Drag icons into place, close to save |
| `/st reload` | `servertransfer.admin` | Reload config and messages |

`servertransfer.use` is granted to everyone, `servertransfer.admin` to operators.
`servertransfer.bypass` (nobody by default) skips the countdown and cooldown.
A server with a `permission` is hidden from players without it.

## Configuration

These are in `plugins/ServerTransfer/config.yml`, with comments.

| Option | Default | |
|---|---|---|
| `language` | `auto` | Language of the messages. `auto` is the language of each player's game |
| `update-check` | `true` | Tell admins and the console when a new version is out |
| `menu.title` | | Title of the menu. In each player's language if empty |
| `menu.rows` | `1` | Rows of the menu (1 to 6). It grows if a server does not fit |
| `menu.filler` | none | Item for empty slots, e.g. `GRAY_STAINED_GLASS_PANE` |
| `menu.show-status`, `menu.show-players` | `true` | Show whether servers are online, and their players |
| `status.refresh-seconds` | `5` | How long a result is used again |
| `status.timeout-ms` | `1500` | How long to wait for an answer, in milliseconds |
| `transfer.countdown-seconds` | `3` | Seconds before the move. `0` for at once |
| `transfer.cancel-on-move`, `transfer.cancel-on-damage` | `true` | Cancel when the player moves or takes damage |
| `transfer.check-online` | `true` | Check for an answer first, and do not move players without one |
| `transfer.cooldown-seconds` | `3` | Seconds before the next move |
| `join-item.enabled` | `false` | Give out an item that opens the menu. Its type, slot and name are under `join-item` too |
| `servers.<ID>` | | `address`, `name`, `icon`, `slot`, `lore`, `permission` |

A server looks like this. Names and lore can use `{online}`, `{max}` (most players) and `{ping}`.

```yaml
servers:
  lobby:
    address: "lobby.example.com"
    name: "<green>Lobby"
    icon: GRASS_BLOCK
    slot: 0
    lore:
      - "<gray>Players: {online}/{max}"
    permission: ""        # if set, players without it do not see this server
```

To change messages, create `plugins/ServerTransfer/lang/messages_en.properties` with only the ones you want to change.
They are listed in [messages.properties](src/main/resources/lang/messages.properties).

## Addresses and proxies

Addresses are sent to the player as you write them. The player's Minecraft looks up SRV records itself, so proxies and hosts that
route by hostname work. The status check looks up SRV records the same way.

The other server can also be a proxy. On Velocity, set `accepts-transfers = true`.

## Updating from 1.x

Just replace the jar. The old `config.yml` is converted on the first start and kept as `config-1.x.yml`.

## Requirements

- Paper 1.20.5 to 26.3, or a fork such as Purpur. It does not run on Spigot or Folia
- Java 21 or newer
- Messages are in English and Japanese, in the language of each player's game
- Sends anonymous usage statistics (server version, number of players and the like) to [bStats](https://bstats.org). To turn it off, set `enabled: false` in `plugins/bStats/config.yml`
- Asks [CraftShelf](https://shelf.aki.sh) twice a day whether a new version is out. It sends only the versions of this plugin and of Minecraft. To turn it off, set `update-check: false` in `config.yml`

## Building

```bash
./gradlew build                     # jar in build/libs, runs the unit tests
./gradlew runServer                 # test server
scripts/smoke-test.sh 1.20.5 26.3   # real servers per version
```

## License

[MIT](LICENSE)
