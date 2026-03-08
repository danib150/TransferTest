# Transfer Test

A simple test plugin for **Lunar Client Apollo Transfer Module** that allows players using Lunar Client to connect to another Minecraft server.

## Features

* Detects if a player is using Lunar Client
* Uses the Apollo Transfer Module
* Simple command to transfer players to another server

## Requirements

* Minecraft server (Spigot / Paper)
* Lunar Client Apollo API installed
* Players must be using Lunar Client

## Usage

Use the command:

```
/connect <ip:port>
```

Example:

```
/connect 127.0.0.1:25565
```

The plugin will send a transfer request to the Lunar Client, which reconnects the player to the specified server.

## Notes

* This only works for players using Lunar Client.
* Vanilla Minecraft players will not be transferred.
* Make sure the destination server is online and accessible.

## Example

```
/connect play.example.net:25565
```

## License

This project is provided for testing and educational purposes.
