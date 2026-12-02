Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 10 Tests angelegt. Ausgeführt ist noch nichts; ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht aus der Pipeline.

**Ein Widerspruch im Code:** Laut Javadoc braucht ein Passwort mindestens **zwölf** Zeichen. Der Code prüft aber `password.length() < 11` (`PasswordPolicy.java:10`) und lässt damit schon **elf** Zeichen durch. Für 100 % muss ein Test die Grenze bei elf Zeichen prüfen, sonst überlebt der Grenzwert-Mutant (`<` → `<=`). Es gibt zwei Möglichkeiten, und beide haben einen Nachteil:
- Wenn der Test elf Zeichen ablehnt, wie die Javadoc es verlangt, schlägt er gegen den aktuellen Code fehl.
- Wenn der Test elf Zeichen akzeptiert, hält er den Fehler fest.

Ich habe die zweite Variante gewählt, weil ich den Code nicht ändern darf. Der Test heißt `acceptsPasswordWithElevenCharacters_currentBehaviourDeviatesFromJavadoc` und hat einen Kommentar. Wenn der Code auf `< 12` korrigiert wird, muss dieser Test auf `assertFalse` umgestellt werden, und ein Test mit genau zwölf Zeichen deckt dann die Grenze ab.

**Welche Tests welche Mutanten treffen sollen:**
- **Leeres Passwort (`null`) und Länge:** Ein `null`-Passwort sowie zehn und elf Zeichen decken die negierte Bedingung, die Grenze und die geänderten Rückgabewerte ab.
- **Ziffer und Großbuchstabe:** Je ein Passwort ohne Ziffer, eines ohne Großbuchstaben und ein gültiges Passwort decken die negierte `isDigit`- und `isUpperCase`-Prüfung und die Bedingung `!digit || !upperCase` ab.
- **Schleife:** `<=` statt `<` in der Schleife und `i--` statt `i++` führen bei jedem gültigen Passwort zu einer Exception. Damit fallen diese Mutanten automatisch.
- **Benutzername:** Fälle mit `null`, leerem Namen, nicht enthaltenem Namen, enthaltenem Namen und enthaltenem Namen in anderer Groß-/Kleinschreibung decken die Prüfung am Ende der Methode ab.

Wenn im Bericht Mutanten überleben, baue ich in der nächsten Runde gezielt Tests dafür.
