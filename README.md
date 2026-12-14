# Kill Leaderboard (Fabric Mod)

A Fabric server mod for Minecraft that adds a `/leaderboard` command, broadcasting a styled top-10 kill leaderboard to chat using real Minecraft player names. Kills are tracked through the vanilla `playerKillCount` scoreboard criterion, so the data persists in your world and works on dedicated servers such as Aternos as well as in singleplayer. This build targets Fabric 1.21.11 with Fabric API.

## Install

On an Aternos (or any dedicated) server:

1. Set the server to Minecraft 1.21.11 and install Fabric Loader 0.20.1 or newer.
2. Add Fabric API to the server's `mods` folder.
3. Upload the built `killboard` jar (version 1.0.0) to the server's `mods` folder. On Aternos, use the "Mods" tab and upload the file there.
4. Restart the server.

For local singleplayer:

1. Install Fabric Loader 0.20.1+ and Fabric API for Minecraft 1.21.11.
2. Put the `killboard` jar into your `.minecraft/mods` folder.
3. Launch the game with the Fabric profile.

Requirements: Minecraft 1.21.11, Fabric Loader >= 0.20.1, Fabric API, Java 21 or newer. The mod runs on both client and server (`environment: *`), but only the server needs it for the command to work.

## Use

1. Join the server. Every joining player is automatically registered on the `kills` objective and receives a short reminder message about the command.
2. Kill other players. Kills are counted automatically by the vanilla `playerKillCount` criterion — no extra configuration needed.
3. Type `/leaderboard` in chat. The mod broadcasts a formatted leaderboard to all players, showing ranks 1–10 with player names and kill counts (top three ranks are highlighted in gold, silver and bronze colors). If no kills have been recorded yet, a friendly placeholder message is shown instead.
4. Scores persist in the world's scoreboard data, so the leaderboard survives restarts.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/e8aa6590-1d1c-4578-8fa9-4902e4b023ea?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=e8aa6590-1d1c-4578-8fa9-4902e4b023ea
