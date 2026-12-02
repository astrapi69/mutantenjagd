Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 15 Tests angelegt. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob alle Mutanten sterben, zeigt erst der Pipeline-Bericht.

**Beschreibung fehlt:** Im Projekt gibt es nur `pom.xml` und `PasswordPolicy.java`. Die Klasse hat weder Javadoc noch Kommentare, und es gibt keine weitere Spezifikation. Deshalb habe ich jede Erwartung aus dem Code abgelesen. Dafür trägt die ganze Testklasse `@Tag("ist-verhalten")`.

**Abweichungen:** Ohne Beschreibung kann ich keine Abweichung zwischen Code und Beschreibung melden. Die Tests prüfen den Ist-Zustand und können deshalb auch nicht rot werden, weil der Code von einer Beschreibung abweicht.

**Prüfpunkte, die ich aus dem Code abgeleitet habe:**
- Ein `null`-Passwort wird abgelehnt.
- Mindestlänge ist 11 Zeichen: 10 Zeichen werden abgelehnt, 11 angenommen.
- Ziffer und Großbuchstabe sind beide Pflicht. Ich prüfe jeweils das Fehlen von einem oder von beiden.
- Ziffer und Großbuchstabe stehen einmal am Anfang und einmal am Ende des Passworts.
- Enthält das Passwort den Benutzernamen, wird es abgelehnt. Der Vergleich ignoriert Groß- und Kleinschreibung, und zwar in beide Richtungen.
- Ein Benutzername, der `null` oder leer ist, führt nicht zur Ablehnung.

Falls die Mindestlänge 11 oder die übrigen Regeln gar nicht gewollt sind, braucht es eine Beschreibung der Klasse. Dann würde ich die Erwartungen dagegen prüfen.
