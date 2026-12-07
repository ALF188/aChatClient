# aChatClient

![GitHub Release](https://img.shields.io/github/v/release/ALF188/aChatClient)
[![MIT License](https://img.shields.io/badge/License-MIT-green.svg)](https://choosealicense.com/licenses/mit/)


aChatClient is a terminal-based Java chat client built with TamboUI. 

## Features
- Username check screen
- Live user list
- Chat message history
- Websocket-based messaging

## Requirements

- Java 26
- Maven (for building)
- An aChat-compatible server
[![Repository](https://img.shields.io/badge/github.com-ALF188%2FaChatServer-30363d?style=flat-square&logo=github)](https://github.com/ALF188/aChatServer)

## Run the client

Download the lastest jar from the [Releases](https://github.com/ALF188/aChatClient/releases/latest) page.

Run the jar file: 

```bash
java -jar aChatClient.jar
```

## Configuration

Override the bind address and ports with JVM system properties:
```bash
java \
  -Dserver.host=localhost \
  -Dserver.port=8080 \
  -Dserver.usernamePort=8081 \
  -jar target/aChatClient-1.0-SNAPSHOT-jar-with-dependencies.jar
```

| Property | Default | Purpose |
| --- | --- | --- |
| `server.host` | `localhost` | Chat and HTTP server host |
| `server.port` | `8080` | WebSocket chat port |
| `server.usernamePort` | `8081` | Username-check HTTP port |

## Build

```bash
mvn clean package
```

## Known Limitations

Currently, the client only allows text to be sent to / from the server.

## AI Assistance

AI was used as a reference to help understand the libraries used. 
No code was generated using AI.