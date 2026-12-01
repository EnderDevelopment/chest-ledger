# Minecraft Chest History Mod

ChestLedger is a Fabric Minecraft mod that records chest-opening events, including the player name, chest coordinates, and date and time. It is a lightweight chest history mod for servers or worlds that need a text-based record of who opened chests; it does not record individual items taken.

## Install

1. Install Minecraft 26.3.
2. Install Java 25 or newer.
3. Install Fabric Loader 0.20.1 or newer.
4. Install Fabric API for Minecraft 26.3.
5. Place the ChestLedger mod JAR in the `mods` directory.
6. Start the Fabric server or game instance once to initialize the mod.

The mod requires Fabric and runs in all declared environments.

## Use

1. Start the Fabric server or world with the mod installed.
2. Open a chest.
3. The mod appends an entry to `chest_history.txt` in the server or game working directory.
4. Each entry includes the player name, chest X, Y, and Z coordinates, and a timestamp using the format `yyyy-MM-dd HH:mm:ss`.
5. Run `/chesthistory` to display the complete contents of the history file in chat or the command source output.

ChestLedger records chest-opening interactions only. It does not track items removed, items inserted, container contents, or separate history files for individual chests.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/bd090af2-75d5-4774-94ce-39a21ff793c9?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=bd090af2-75d5-4774-94ce-39a21ff793c9
