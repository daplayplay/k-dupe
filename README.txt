K-DUPE — Fabric 26.4.1

What it does:
- Press K to request a copy of the item in your main hand.
- The server creates and drops the copied stack beside the player.
- The server command is restricted to operators (permission level 2).
- It does not require Creative mode.

IMPORTANT:
This is a server-authorized feature, not a client exploit. Install the mod on BOTH
the Aternos Fabric server and each client that should use the K key.
Only server operators can use /kdupe or the K shortcut.

Build:
1. Install JDK 25.
2. Open this folder in IntelliJ IDEA as a Gradle project.
3. Let Gradle sync.
4. Run: gradlew build
5. The mod jar will be in build/libs/.

Aternos:
- The server must use Fabric 26.4.1.
- Install this mod and the matching Fabric API on the server.
- Restart the server after installation.

Note:
This source project has not been compiled or tested in this environment. If Gradle
reports a mapping or Loom-version error, share the full error so the project can
be adjusted to the exact 26.4.1 toolchain.
