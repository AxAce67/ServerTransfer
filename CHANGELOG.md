# Changelog

All notable changes to this project are documented here. Versions follow
[Semantic Versioning](https://semver.org/).

## 2.1.0 - 2026-12-24

- New look for the chat: a mark shows whether something worked, lists and help are easier to read, and commands can be clicked
- `/st list` has a button to join each server

## 2.0.2 - 2026-12-23

- The title of the menu and the name of the item that opens it are in the language of each player's game, unless you set your own in `config.yml`
- `/st add` tells you when the address only works for players on the same computer, such as `127.0.0.1`
- Fixed: the locked menu item could be put into item frames, on armor stands or given to allays, and a new one was handed out afterwards
- Fixed: teleporting, or riding away in a minecart, did not cancel the countdown
- Fixed: a server that never finished its status answer left players stuck at "already being moved" until they reconnected
- Fixed: several servers that do not answer held up the status check of the others
- Fixed: `/st add` wrote over a server that was in `config.yml` but not loaded, because of a mistake in it or because it was just added by hand
- Fixed: `/st remove` did not find a server that was left out because of a mistake in its settings
- Fixed: `/st add` said it had added a server when the menu was already full
- Fixed: stopping the server while an admin was dragging an icon in `/st edit` left the icon in their inventory
- Fixed: swords and tools used as icons showed their attack damage before Minecraft 1.21.5
- Fixed: `language: ja_JP` gave English messages; it is now the same as `ja`

## 2.0.1 - 2026-12-23

- Sends anonymous usage statistics to bStats; turn it off in `plugins/bStats/config.yml`
- Fixed: with a mistake in `config.yml`, `/st add`, `/st remove` and `/st edit` overwrote the file and lost every server;
  now nothing is changed and you are told
- Fixed: changes made by hand in `config.yml` but not loaded yet are kept by those commands
- A `config.yml` with a mistake is no longer replaced by the defaults: the settings from before stay in use, and at startup
  the plugin does not start

## 2.0.0 - 2026-11-23

A rewrite. The 1.x config is converted automatically and kept as `config-1.x.yml`.

### Added

- `/st <server>` to move directly, `/st list` with status and ping, `/st send <player|@a> <server>`.
- `/st add` and `/st remove`; `/st edit` now only arranges the existing servers.
- Status ping with the current protocol, run in parallel and cached; ping shown in the list.
- Cooldown between transfers, cancel on damage, `servertransfer.bypass`.
- Menu filler item, `{online}`, `{max}` and `{ping}` placeholders, MiniMessage text.
- Messages per player language, overridable from the plugin folder.
- Support for Paper 1.20.5 through 26.x, tested on real servers in CI.

### Changed

- Players are transferred to the address as written. The client resolves SRV records itself, so proxies
  and hosts that route by hostname work.
- Config layout (`menu`, `status`, `transfer`, `join-item`; servers use `name` and `icon`).

### Fixed

- Items placed in the editor were lost, and menu icons could be taken out of the menu.
- Saving the editor dropped the lore and permission of servers.
- Menus were recognised by their title, so other inventories with the same title reacted.
- Clicks were matched by display name, so two servers with the same name went to the same place.
- A countdown kept running after the player left, and clicking twice started two countdowns.
- Any compass opened the menu, not only the join item; `join-item-name` was ignored.
- Config and permissions were read off the main thread; servers were pinged one after another.
- `/st setting abc` threw an exception.
- The Gradle wrapper was missing from the repository.

## 1.0

First release.
