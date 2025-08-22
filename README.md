# Javalin WebSocket Test

A minimal Javalin project for experimenting with WebSocket endpoints and basic HTTP routes.

## Prerequisites
- Java 17+ (or the version specified in `build.gradle`)
- Gradle (or use the Gradle wrapper if present)

## Getting Started
1. Clone the repo:
   ```bash
   git clone https://github.com/websocket-testing/socket-javalin.git
   cd socket-javalin
   ```
2. Build the project:
   ```bash
   ./gradlew build
   ```
   On Windows PowerShell:
   ```powershell
   .\gradlew.bat build
   ```
3. Run the app (adjust the main class if different):
   ```bash
   ./gradlew run
   ```
   PowerShell:
   ```powershell
   .\gradlew.bat run
   ```

## Project Structure
- `src/main/java` - Application source
- `src/test/java` - Tests
- `build.gradle` / `settings.gradle` - Build configuration

## WebSocket Testing
If a WebSocket endpoint is available (e.g., `/ws`), connect using a client like `wscat` or a browser.

Example with `wscat`:
```bash
wscat -c ws://localhost:7000/ws
```

## License
MIT
