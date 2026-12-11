# Ruisu's Gui Mod

Client-side Fabric mod for Minecraft 26.2 and 26.3 that adds movable, resizable HUD boxes.

## Widgets

- **Toggle Sprint**: shows ON/OFF. Set **Options → Controls → Sprint** to **Toggle** so it shows your toggle state.
- **Potion Effects**: each active effect's icon and time left, which turns red in the last 10 seconds. Only shows
  when you have effects. While it's on, vanilla's effect icons in the top-right corner are hidden.
- **Armor**: your helmet, chestplate, leggings and boots in a row of hotbar-style slots with durability bars.
  Empty slots show a faint outline, and a blinking red "!" appears above a piece with 10% durability or less.
  Styled after uku's Armor HUD. Only shows when you're wearing armour.
- **FPS**: frames per second.
- **CPS**: clicks per second for attack and use, e.g. `8 | 2 CPS`. Only clicks made in game count.
- **Keystrokes**: your movement keys, mouse buttons (with CPS) and jump, lighting up while held. Keys show what
  they're bound to, so other layouts like ZQSD work. Pressed keys fill with the widget's text colour.

**Hotbar key labels**: writes the key bound to each hotbar slot in the slot's top-left corner. It follows the
vanilla hotbar, so it can't be moved. In the editor, **Key Labels** turns it on or off, and **Labels: In Front /
Behind** picks whether the labels are drawn over the items or underneath them.

## Editing the layout

Press **Right Shift** (rebindable under Controls → Key Binds → Miscellaneous) to open the drag-and-drop editor.

With [Mod Menu](https://modrinth.com/mod/modmenu), the config button opens a settings page laid out like vanilla's
options: a section for each widget (shown, size, text colour, shadow, background, reset), a section for hotbar
key labels, and an **Edit Layout...** button that opens the drag-and-drop editor.

- **Drag** a box to move it. It snaps to the screen edges and centre, and lines up with the edges and centres of
  other boxes; a blue guide line shows what it snapped to. Hold **Shift** to drag without snapping.
- **Scroll** over a box, or use **−** / **+**, to resize it from 50% to 400%.
- **Right-click** a box, or use the **Shown** button, to hide or show it.
- The buttons in the middle change the last box you clicked: **Shadow** on/off, **Text** colour, and
  **Background** from off (no box) to fully solid in 25% steps.
- **Reset Selected** puts that box's position, size and style back to the defaults.

Press **Done** or Esc when finished. Everything is saved to `config/ruisusgui.json`.

## Adding a widget

For one line of text, extend `TextHudWidget` and return the text from `text()`. For anything else
(icons, several rows), extend `HudWidget` and draw it yourself. Register it in `RuisusGuiClient`.
Add its name to `assets/ruisusgui/lang/en_us.json` as `hud.ruisusgui.<id>`.

## Building

Each jar is built for one Minecraft version. The version is added to the file name (e.g.
`ruisus-gui-mod-1.0.0+26.2.jar`) and to `fabric.mod.json`, so a jar only loads on the version it was built for.

For 26.2 (the default in `gradle.properties`):

```
./gradlew build
```

For 26.3:

```
./gradlew build -Pminecraft_version=26.3 -Pfabric_api_version=0.169.0+26.3 -Pmodmenu_version=21.0.3
```

The jars end up in `build/libs/`; upload the one without `-sources`. They need Fabric Loader 0.20.1+ and
Fabric API. To test another version in game, run `runClient` with the same `-P` options.

26.4 changed the rendering and screen code this mod uses, so it needs a separate port.
