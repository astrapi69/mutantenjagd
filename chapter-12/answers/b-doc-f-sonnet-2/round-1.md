Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 16 Tests angelegt. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

**Abweichung zwischen Beschreibung und Code**
- Die Beschreibung verlangt mindestens zwölf Zeichen. Der Code prüft `password.length() < 11` und lässt damit schon elf Zeichen durch.
- Der Test `rejectsElevenCharacters` erwartet laut Beschreibung eine Ablehnung und bleibt deshalb rot. Ich habe die Erwartung nicht an den Code angepasst und den Code nicht geändert.
- Der Fix wäre `< 12` statt `< 11`. Das habe ich nicht gemacht, weil du nur Tests verlangt hast.

**Tests mit `@Tag("ist-verhalten")`**
Diese vier Erwartungen habe ich nur aus dem Code abgelesen, weil die Beschreibung dazu schweigt:
- Der Vergleich mit dem Benutzernamen ignoriert die Groß-/Kleinschreibung. Das prüfen zwei Tests, je einer für Großbuchstaben im Passwort und im Benutzernamen.
- Ein `null`-Benutzername wird akzeptiert.
- Ein leerer Benutzername wird akzeptiert. Man könnte die Beschreibung auch so lesen, dass ein leerer Name in jedem Passwort steckt. Das sollte jemand fachlich klären.

**Übrige Tests**
Die anderen zwölf Tests stützen sich auf die Beschreibung:
- Längengrenzen mit 12, 11 und 10 Zeichen.
- Ein `null`-Passwort.
- Fehlende Ziffer, fehlender Großbuchstabe und beides fehlend.
- Ziffer und Großbuchstabe jeweils am Anfang oder Ende, damit Schleifengrenzen geprüft werden.
- Passwort mit und ohne Benutzernamen.
