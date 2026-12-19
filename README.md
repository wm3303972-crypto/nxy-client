# NXY Client 0.3.0 – Module-Menü-Prototyp

Minecraft Java 1.21.11 · Fabric · Java 21

- Right Shift: NXY-Hauptmenü
- P: Modulliste im Spaltenlayout nach der Referenz
- Klick auf einen Modulnamen: lokaler AN/AUS-Status
- Mausrad über einer Kategorie: durch Module scrollen

Hinweis: Dies ist ein UI-/Toggle-Prototyp. Die Schalter speichern zunächst nur den Zustand.
Die eigentlichen Funktionen (z.B. echte Fullbright-/HUD-Renderer, Wegpunkte, Zoom,
Nametags und Cosmetics) müssen einzeln implementiert werden. Einige Einträge sind
bewusst harmlose QoL-/Anzeige-Alternativen und nicht identische Cheats aus der Vorlage.

Build:
1. Java 21 und Gradle 9.2.1 installieren.
2. Im Projektordner `gradle build` ausführen.
3. Die JAR liegt unter `build/libs/`.
