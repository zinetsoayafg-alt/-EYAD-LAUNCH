# EYAD LAUNCHER — Source customization

This is a branded source fork of MojoLauncher (LGPL-3.0), retaining the upstream Java launcher engine and its existing functionality.

## Branding changes in this package
- Android display name changed to EYAD Launcher in localized string resources.
- Android application ID changed to `com.eyad.launcher` (debug suffix remains `.debug`).
- Internal Java namespace remains `git.artdeell.mojo` to avoid breaking upstream source references.

## Existing upstream capabilities retained
- Minecraft Java Edition runtime and version management.
- Existing authentication choices supported by upstream (offline/local profile where permitted, and Microsoft authentication). Offline profiles do not bypass authentication on servers that require Microsoft authentication.
- Existing Forge/Fabric and modpack installation/import support as provided by upstream.
- Existing game controls, renderer settings, and profile/instance management.

## EYAD dashboard integration in this revision
- Added a native Android EYAD home screen and made it the first screen after the original storage/runtime initialization.
- Java Edition opens the bundled MojoLauncher engine in the same installed app (it does not launch a second Mojo app).
- Bedrock button detects the official package if installed and opens it; otherwise it opens the official Google Play listing. It does not download or redistribute the game APK.
- Mod management routes into the existing Java launcher mod/version workflow. Skin management opens the official Minecraft profile skin page; a custom in-app skin editor is not included.
- Existing upstream account/authentication rules remain unchanged: local Offline profiles are for single-player and servers that permit them; Microsoft-required servers still require Microsoft authentication.

## Remaining limitations
- Bedrock's game engine is not embedded into this Java launcher; it is opened as the separately installed official app.
- The skin button links to the official profile page; it is not a built-in editor.
- This archive is source code, not a built or signed APK. The native submodules and Android SDK/NDK are required to build it.

## Required source components
The repository declares four Git submodules: `glfw`, `mojoexec`, `sdl`, and `NoBlocklist`. GitHub ZIP downloads do not include submodule contents. Initialize them with:

```bash
git submodule update --init --recursive
```

Then build using the upstream instructions and the matching Android SDK/NDK.

## License
This project includes MojoLauncher and third-party components under their respective licenses. Preserve the upstream `LICENSE`, copyright notices, and third-party license information. MojoLauncher is LGPL-3.0; see `LICENSE` and the upstream README for component licenses.
