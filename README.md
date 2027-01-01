![ChatClean](banner.svg)

# ChatClean

Timestamp chat and stack consecutive identical unsigned messages. Signed messages stay separate.

![Animated illustration](preview.gif)

## Installation
Download [ChatClean-1.1.0.jar](https://github.com/worldw1/ChatClean/releases/latest) and place it alongside Fabric API in your mods folder. Requires Minecraft Java 1.21.11, Fabric Loader 0.18.4+ and Java 21.

## New in 1.1.0
Offer timestamps with second precision. Existing installations can add the line below manually. Use true or false for switches, decimal numbers for counts and 0xRRGGBB for colours.

    seconds=0

## Settings
After the first launch close Minecraft and edit config/chatclean.properties. Restart to apply. Switches use 1 for on and 0 for off. HUD coordinates use scaled pixels from the upper left.

    timestamps=1
    stack=1
## Build
Open settings.gradle in IntelliJ with Java 21 and Gradle 9.2.1. Run gradle clean build and find the remapped JAR under build/libs. Preview is illustrative. Gameplay testing pending.

© 2026 [worldw1](https://github.com/worldw1) · All rights reserved.
