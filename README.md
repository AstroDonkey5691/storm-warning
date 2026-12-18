# Storm Warning

A client-side Fabric mod that sends a message when a thunderstorm starts or stops.

## Features

- Detects thunderstorm start and stop
- Configurable message type: `chat`, `actionbar`, or `title`
- Configurable messages
- 100% client-side — works on any server, no server plugin needed

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/)
2. Install [Fabric API](https://modrinth.com/mod/fabric-api)
3. Drop `storm-warning-1.0.0.jar` in your `mods/` folder

## Configuration

Edit `config/storm-warning.json` in your `.minecraft` folder:

| Option | Values |
|---|---|
| `messageType` | `chat`, `actionbar`, `title` |
| `startMessage` | any string |
| `stopMessage` | any string |

## License

MIT   
