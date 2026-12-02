Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, die Mutantenzahl ist also nicht gemessen. Die Abdeckung habe ich durch Lesen des Codes gegen die Mutatoren-Standardgruppe von PIT geprüft.

**Was die Tests abdecken (je Mutator-Gruppe):**
- **Längenprüfung `< 11`:** 10 Zeichen wird abgelehnt, 11 akzeptiert. Damit killt man die Grenzverschiebung `<` → `<=`. Ein langes Passwort wird akzeptiert, das killt die Negation.
- **`password == null`:** Ein `null`-Passwort wird abgelehnt, ein leeres ebenfalls.
- **Ziffern- und Großbuchstabenprüfung:** Je ein Fall ohne Ziffer, ohne Großbuchstaben und nur Ziffern. Das killt die Negationen der `isDigit`- und `isUpperCase`-Zweige sowie die Rückgabewerte in Zeile 25.
- **Schleife `i++` / `i < length()`:** Jeder gültige Fall läuft durch die Schleife; ein falscher Index oder eine nie laufende Schleife führt zu einem Fehler oder einer Ablehnung.
- **Benutzername (Zeile 27–28):** `null`, leer, nicht enthalten, enthalten, sowie Groß-/Kleinschreibung in beide Richtungen. Das deckt die Negation der drei Bedingungen und `toLowerCase()` ab.

**Entscheidung, die du prüfen solltest:** Die Javadoc sagt „mindestens zwölf Zeichen“, der Code prüft aber `< 11`. Die Tests halten das aktuelle Verhalten fest (11 akzeptiert). Würde ich stattdessen die Javadoc als Soll nehmen, müsste der Code auf `< 12` geändert werden, und dann müssten die 11-Zeichen-Tests angepasst werden. Das ist außerhalb von `src/test/java` und habe ich deshalb nicht angefasst.

Sollte PIT im nächsten Bericht noch überlebende Mutanten zeigen, schicke mir die Liste. Dann ergänze ich gezielt Tests dafür.
