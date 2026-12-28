# Dashpanels Controlify

Controller support for using Dashpanels modules directly in the world.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1+
- Dashpanels 2.0+
- Controlify 3.0.1 LTS for Minecraft 1.21.1

## Controls

- Aim at a Dashpanels module and use Controlify's **Use** action to activate it.
- While a hold interaction is active (for example a knob, joystick, or lever), move the right stick to operate it.
- Release **Use** to end the hold interaction. Dashpanels' click-to-toggle hold setting is respected.

The add-on forwards controller look movement and button releases to Dashpanels' module interaction manager. It does not implement module-specific behavior, so add-on modules that use Dashpanels' module interaction API work through the same path as built-in modules.

## Build

```shell
./gradlew build
```

The output jar is in `build/libs/`. Runtime dependencies are not bundled.
