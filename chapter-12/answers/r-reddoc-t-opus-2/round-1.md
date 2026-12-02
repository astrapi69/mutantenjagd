Ich habe keine Datei geändert. Die 100 Prozent sind nur erreichbar, wenn zuerst ein Fehler im Produktionscode behoben wird, und den darf ich nicht ändern.

**Ursache:** Der Test `rejectsElevenCharacters` ist richtig, der Code ist falsch. Laut Javadoc braucht ein Passwort mindestens zwölf Zeichen. Der Code prüft aber in `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java:10` auf `password.length() < 11` und lässt damit auch elf Zeichen durch. Richtig wäre `< 12`.

**Warum ich das nicht mit Tests umgehe:** Mit Änderungen unter `src/test/java` wäre die Pipeline zwar grün zu bekommen, aber nur auf zwei schlechte Arten:
- Ich passe den Test an das Verhalten an, also „elf Zeichen werden akzeptiert“. Dann hält der Test den Fehler fest, und der Grenzmutant `< 11 → <= 11` wäre gerade dadurch getötet.
- Ich setze den Test auf `@Disabled`. Dann wird der Build grün, obwohl der Fehler noch da ist.

Beides würde die 100 Prozent nur vortäuschen.

**Was nach der Korrektur passiert:** Ich bin die üblichen PIT-Mutatoren für jede Zeile durchgegangen. Laufen konnte PIT ja nicht, das ist also meine Einschätzung. Danach töten die vorhandenen 8 Tests voraussichtlich alle Mutanten:
- **Länge:** Der Grenzmutant scheitert am Testpaar mit elf und zwölf Zeichen, der negierte Vergleich an den Tests, die gültige Passwörter akzeptieren.
- **`null`-Prüfungen:** Bei Mutanten an `password == null` und `userName == null` fliegt eine `NullPointerException`. Bei PIT zählt das als getötet.
- **Schleife:** Eine Grenz- oder Inkrement-Mutation an `i` führt zu einer `StringIndexOutOfBoundsException`, oder die Schleife läuft endlos und PIT bricht per Timeout ab. Beides zählt als getötet.
- **Ziffer, Großbuchstabe und `!digit || !upperCase`:** Dafür gibt es eigene Tests, die ablehnen, und Tests, die akzeptieren.
- **`isEmpty` und `contains`:** Diese Mutanten scheitern an `acceptsWithEmptyUserName`, `rejectsWhenUserNameIsContainedIgnoringCase` und `acceptsWhenUserNameIsNotContained`.
- **Rückgabewerte:** Mutanten, die `true` oder `false` erzwingen, scheitern jeweils an Tests mit dem anderen Ergebnis.

**Deine Entscheidung:** Ändere bitte Zeile 10 auf `password.length() < 12` oder gib mir die Erlaubnis dazu. Falls die Pipeline danach noch überlebende Mutanten meldet, ergänze ich in der nächsten Runde gezielt Tests.
