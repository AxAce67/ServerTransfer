Players pick a server from a menu and are moved there. It uses Minecraft's own transfer feature (1.20.5 and newer), so you do not need a proxy such as BungeeCord or Velocity.

## How a move works

### Pick a server

Open the menu with `/st` and pick one. `/st list` shows the servers in chat, and clicking one takes you there.

![The servers listed in chat](https://shelf.aki.sh/media/34d43086d1243f00538ee9851546b18a68256be8149b5c855f3a0ba773bbeeeb)

### Move

![The countdown before a move](https://shelf.aki.sh/media/f476d7f44844dee81a68a324171486392fd18da176ecf630c7da761394b85474)

A 3-second countdown runs before the move. Moving or taking damage cancels it. Players are not sent to a server that does not answer.

### Arrange the menu

![Arranging the menu](https://shelf.aki.sh/media/b06503d3b494fa8559edead6677074e4737ff16a249092623c5e775e4056b435)

Admins drag the icons into place with `/st edit`. Closing it saves.

## Features

- The menu shows whether each server is online and how many players it has. `/st list` also shows the ping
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

## Commands

| Command | |
|---|---|
| `/st` | Open the menu |
| `/st <server>` | Move to that server |
| `/st list` | List the servers. Click one to move |
| `/st send <player\|@a> <server>` | Move other players (admins) |
| `/st add <id> <address>` | Add a server (admins) |
| `/st edit` | Drag the icons into place (admins) |

The other commands, the permissions and the settings are in the [README](https://github.com/AxAce67/ServerTransfer#readme).

## Troubleshooting

### Players are disconnected with an error

Set `accepts-transfers` to `true` in `server.properties` of the server they are sent to, and restart it. If that server is a Velocity proxy, set `accepts-transfers` to `true` in `velocity.toml`.

### A running server is shown as offline

Check that the server with this plugin can reach the address you wrote. If the other server is slow to answer, raise `status.timeout-ms` (1500 by default).

Sometimes players can reach a server that your server cannot. In that case set `transfer.check-online` to `false`, and players are sent without a check.

### I can move, but others cannot

Check that the address is not `localhost` or one starting with `192.168.`. It is sent to players as written, so it has to be one that works from outside.

### A server is missing from the menu

If `permission` is set for that server, players without the permission do not see it. Leave it empty to show the server to everyone.

### The move stops halfway

Moving or taking damage during the 3 seconds before the move cancels it. You can change this with `transfer.cancel-on-move` and `transfer.cancel-on-damage`. With `transfer.countdown-seconds: 0`, players move at once.

## Requirements

- Paper 1.20.5 to 26.3, or a fork such as Purpur. It does not run on Spigot or Folia
- Java 21 or newer
- Messages are in English and Japanese, in the language of each player's game

### Connections to other sites

- Sends anonymous usage statistics (server version, number of players and the like) to [bStats](https://bstats.org). To turn it off, set `enabled: false` in `plugins/bStats/config.yml`
- Asks [CraftShelf](https://shelf.aki.sh) twice a day whether a new version is out. It sends only the versions of this plugin and of Minecraft. To turn it off, set `update-check: false` in `config.yml`

If something is wrong, please report it on [GitHub](https://github.com/AxAce67/ServerTransfer/issues).
