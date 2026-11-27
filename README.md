# Stack Attack

A falling-blocks game made with [libGDX](https://libgdx.com/). It runs in a browser, on a desktop and on Android, and
is built so a small child can play it on a phone. (The repo is still called Tetris; the game isn't, because "Tetris"
is a trademark.)

**Play it:** https://nkosie199.github.io/Tetris/

## How it plays

Blocks fall into a 10-wide board. Move and turn them to fill whole rows; a full row clears and scores 50 points per
line. Every 10 lines the level goes up and blocks fall faster. The game ends when a new block has no room.

## Screens

- **Menu**: Play, How to play, Settings, and the best score on this device.
- **How to play**: the goal, and every on-screen button next to the keys that do the same.
- **Settings** (saved in the browser): on-screen buttons (Auto shows them on touch screens, Always, Off), speed
  (Gentle, Normal, Fast) and "Show where it lands" (a faint copy of the block where it will land).
- **Pause** (the Pause button, P or Esc, or leaving the tab): Keep playing, Start again, Menu.
- **Game over**: the score, "New best score!" when it is one, Play again and Menu.

## Controls

| | Keyboard | On-screen buttons |
|---|---|---|
| Move left / right | Left / Right or A / D (hold to repeat) | Left / Right (hold to repeat) |
| Turn | Up, W or X | Turn |
| Fall faster | Down or S (hold) | Faster (hold) |
| Drop straight down | Space | Drop |
| Pause | P or Esc | Pause (top of the side panel) |
| Menus | Up / Down to choose, Enter or Space to pick, Esc to go back | Tap |

The on-screen buttons sit under the board when the phone is upright and either side of it when it is sideways, so
fingers never cover the board. Several fingers work at once. With the buttons turned off, tapping the board still
works: the left or right third moves, the middle turns, the bottom fifth drops.

## Platforms

- **Browser** (what LuckyB players get): fills the window and keeps the board's shape. On a desktop browser, click the
  game once so it gets the keyboard.
- **Desktop** (Windows, macOS, Linux): a 540x760 window.
- **Android**: needs the Android SDK to build.

## Build and run

- Desktop: `gradlew lwjgl3:run` (Windows: `gradlew.bat lwjgl3:run`).
- Browser: `gradlew html:dist` builds into `html/build/dist`; serve it, e.g.
  `python -m http.server 8090 --directory html/build/dist`, then open http://localhost:8090.
- Android: `gradlew android:installDebug android:run`.
- Tests: `gradlew core:test` checks the game rules in `core/src/main/java/com/mygdx/tetris/Board.java`. Screens and
  buttons are in `StackAttack.java`, `MenuScreen.java`, `PlayScreen.java` and the `ui` package.

## Deploy

Every push to `master` runs `.github/workflows/web.yml`, which builds the browser version and pushes it to the
`gh-pages` branch. GitHub Pages serves it at https://nkosie199.github.io/Tetris/ (Pages is turned on in the repo's
Settings → Pages: deploy from branch `gh-pages`, `/ (root)`).

**Put it on LuckyB:** Profile → Publish a Game, Launch Mode **New Tab**, the link above as Launch URL, 1 COA. The full
process is in LuckyB's `docs/HOST_YOUR_GAME.md`.

## Project layout

The project was generated with [gdx-liftoff](https://github.com/libgdx/gdx-liftoff).

### Modules

- `core`: Main module with the application logic shared by all platforms.
- `lwjgl3`: Primary desktop platform using LWJGL3; was called 'desktop' in older docs.
- `android`: Android mobile platform. Needs Android SDK.
- `ios`: iOS mobile platform using RoboVM.
- `html`: Web platform using GWT and WebGL. Supports only Java projects.

### Gradle

This project uses [Gradle](https://gradle.org/) to manage dependencies.
The Gradle wrapper was included, so you can run Gradle tasks using `gradlew.bat` or `./gradlew` commands.
Useful Gradle tasks and flags:

- `--continue`: when using this flag, errors will not stop the tasks from running.
- `--daemon`: thanks to this flag, Gradle daemon will be used to run chosen tasks.
- `--offline`: when using this flag, cached dependency archives will be used.
- `--refresh-dependencies`: this flag forces validation of all dependencies. Useful for snapshot versions.
- `android:lint`: performs Android project validation.
- `build`: builds sources and archives of every project.
- `cleanEclipse`: removes Eclipse project data.
- `cleanIdea`: removes IntelliJ project data.
- `clean`: removes `build` folders, which store compiled classes and built archives.
- `eclipse`: generates Eclipse project data.
- `html:dist`: compiles GWT sources. The compiled application can be found at `html/build/dist`: you can use any HTTP server to deploy it.
- `html:superDev`: compiles GWT sources and runs the application in SuperDev mode. It will be available at [localhost:8080/html](http://localhost:8080/html). Use only during development.
- `idea`: generates IntelliJ project data.
- `lwjgl3:jar`: builds application's runnable jar, which can be found at `lwjgl3/build/libs`.
- `lwjgl3:run`: starts the application.
- `test`: runs unit tests (if any).

Note that most tasks that are not specific to a single project can be run with `name:` prefix, where the `name` should be replaced with the ID of a specific project.
For example, `core:clean` removes `build` folder only from the `core` project.
