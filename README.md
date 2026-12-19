# Bamboo Client — Fabric starter

A clean, purple-accented ClickGUI starter for Minecraft Java 1.21.11.

## Current state
- Fabric client mod entrypoint
- Right Shift opens the Bamboo GUI
- Category navigation
- Module cards with local on/off toggles
- Basic search placeholder and scrolling
- No credential collection, hidden processes, self-deletion, or external telemetry

**Important:** This is a starter interface, not a complete clone of Corz. The listed modules are UI placeholders; they do not perform gameplay actions yet. Some categories include safe utility ideas. Add and test features individually.

## Build on GitHub
1. Create a new GitHub repository.
2. Extract this ZIP and upload the *contents* of the `BambooClient` folder to the repository root.
3. GitHub Actions will build the JAR automatically on push.
4. Open **Actions**, select the latest successful build, and download the `bamboo-client` artifact.
5. Put the resulting JAR in your Minecraft `mods` folder with Fabric Loader and Fabric API for 1.21.11.

## Build locally
Install JDK 21 and Gradle 8.14+ then run:
- Windows: `gradle build`
- Linux/macOS: `gradle build`

The JAR will be in `build/libs/`.

## Controls
- Right Shift: open/close GUI
- Escape: close GUI
- Click a category to switch pages
- Click a module card to toggle its UI state
- Mouse wheel: scroll the module list

## Safety and development
The project is plain source code. Review changes before building. Do not add code that reads Minecraft session tokens, passwords, browser data, or runs hidden shell commands.
