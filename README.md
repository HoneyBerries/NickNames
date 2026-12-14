# NickNames

Custom, [MiniMessage](https://docs.advntr.dev/minimessage/format.html)-formatted nicknames for [Paper](https://papermc.io) 26.3. Nicknames are stored in SQLite, so they survive logging out and server restarts.

| Command             | Description                                       |
|---------------------|---------------------------------------------------|
| `/nick <nickname>`  | Set your nickname (spaces and MiniMessage allowed). |
| `/unnick`           | Remove your nickname and go back to your real name. |

Both commands are player-only and currently available to everyone (there are no permission nodes yet). Running `/nick` with nothing after it just shows the usage.

The plugin does not limit the length of a nickname, check that it is unique, or restrict which MiniMessage tags can be used (that includes click and hover events), so keep that in mind before running it on a public server.

## Formatting

The nickname is parsed as MiniMessage and set as your display name and your tab list name, so it shows up in the tab list and in chat wherever the server uses display names:

```
/nick <red>Berry
/nick <gradient:red:blue>Honey Berries</gradient>
/nick <rainbow>Pepmon
/nick <#ff8800>Orange
```

## Storage

Nicknames live in `plugins/NickNames/nicknames.db`, keyed by player UUID, so they keep working if a player changes their Minecraft username. The raw MiniMessage text is saved and re-applied when the player joins. All database work runs on its own thread, so it never blocks the server. The SQLite driver is bundled in the jar.

If the database can't be opened when the server starts, the plugin disables itself. If a save fails, the player is told the nickname will reset when they log out.

## Build

Requires JDK 25. The Gradle wrapper is included:

```
./gradlew build
```

The jar is written to `build/libs/NickNames-<version>.jar`.

## Authors

HoneyBerries and Pepmon270 - [honeyberries.net](https://honeyberries.net)
