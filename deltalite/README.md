# DeltaLite (Fabric 1.21.11, client-side)

Modules: KillAura (R), AimBot (G), TriggerBot (H). Rebind in Controls -> DeltaLite.

## Build
1. Generate a fresh project at https://fabricmc.net/develop/template (Minecraft 1.21.11, any mod id).
   That gives you correct build.gradle / gradle.properties / Loom / Fabric API versions.
2. Delete the template's example source; copy `src/` from this archive over it
   (replace fabric.mod.json; keep your template's loom/fabric-api versions).
3. `./gradlew build` -> jar in build/libs/. Drop into mods/ with Fabric API.

Code uses Yarn names. If your template uses Mojang mappings, rename classes accordingly
(or switch the template to Yarn).

## Settings
Fields at the top of each module class (range, speed, fov, cooldown) and in Targeting.java.
Use in singleplayer, your own server, or where the rules allow it; most public servers ban this.
