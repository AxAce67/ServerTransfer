# Changelog

All notable changes to this project are documented here. Versions follow
[Semantic Versioning](https://semver.org/).

## 2.2.2 - 2026-12-30

### Fixed

- Included the bStats license in the plugin jar

## 2.2.1 - 2026-12-30

### Fixed

- Saving a menu left open during a reload could undo changes to the server list
- A transfer countdown could still send a player to the old destination after a reload
- A late status reply could replace a newer result

## 2.2.0 - 2026-12-25

### Added

- Admins and the console are told when a new version is out, with a link to what changed. `update-check: false` turns that off

## 2.1.0 - 2026-12-24

### Added

- `/st list` has a button to join each server

### Changed

- New look for the chat: a mark shows whether something worked, and commands can be clicked

## 2.0.2 - 2026-12-23

### Changed

- The title of the menu and the name of the item that opens it are in the language of each player's game, unless you set your own
- `/st add` tells you when the address only works for players on the same computer, such as `127.0.0.1`

### Fixed

- The locked menu item could be put into item frames, on armor stands or given to allays, and a new one was handed out afterwards
- Teleporting, or riding away in a minecart, did not cancel the countdown
- A server that never finished its status answer left players stuck at "already being moved" until they reconnected
- Several servers that do not answer held up the status check of the others
- `/st add` wrote over a server that was in `config.yml` but not loaded, because of a mistake in it or because it was just added by hand
- `/st remove` did not find a server that was left out because of a mistake in its settings
- `/st add` said it had added a server when the menu was already full
- Stopping the server while an admin was dragging an icon in `/st edit` left the icon in their inventory
- Swords and tools used as icons showed their attack damage before Minecraft 1.21.5
- `language: ja_JP` gave English messages

## 2.0.1 - 2026-12-23

### Added

- Sends anonymous usage statistics to bStats; turn it off in `plugins/bStats/config.yml`

### Changed

- A `config.yml` with a mistake is no longer replaced by the defaults: the settings from before stay in use, and at startup the plugin does not start

### Fixed

- With a mistake in `config.yml`, `/st add`, `/st remove` and `/st edit` overwrote the file and lost every server
- Those commands lost changes made by hand in `config.yml` but not loaded yet

## 2.0.0 - 2026-11-23

A rewrite. When updating from 1.0, replace the jar; the old settings are converted. Every server that players move to needs `accepts-transfers=true` in its `server.properties`.

### Added

- `/st <server>` to move directly, `/st list` with status and ping, `/st send <player|@a> <server>`
- `/st add` and `/st remove` add and remove servers; `/st edit` arranges them
- The status and ping of all servers are checked at the same time
- A wait between transfers, a countdown that damage calls off, and `servertransfer.bypass` to skip them
- Menu filler item, `{online}`, `{max}` and `{ping}` placeholders, MiniMessage text
- Messages in each player's language, which you can change in the plugin folder
- Works on Paper 1.20.5 to 26.x

### Changed

- Players are sent to the address as you wrote it, so proxies and hosts that go by the hostname work
- The settings are arranged anew (`menu`, `status`, `transfer`, `join-item`)

### Fixed

- Items placed in the editor were lost, and menu icons could be taken out of the menu
- Saving the editor dropped the lore and permission of servers
- Menus were recognised by their title, so other inventories with the same title reacted
- Clicks were matched by display name, so two servers with the same name went to the same place
- A countdown kept running after the player left, and clicking twice started two countdowns
- Any compass opened the menu, not only the join item; `join-item-name` was ignored
- Servers were pinged one after another, which could hold up the server
- `/st setting abc` threw an exception

## 1.0

First release.
