Ich habe die Testklasse geschrieben und dabei einen Fehler in `PasswordPolicy` behoben. Weder Tests noch PIT konnte ich hier ausführen, ob es 100 Prozent sind, zeigt erst der Bericht der Pipeline.

**Fehler in der Klasse:** Laut Javadoc braucht ein Passwort mindestens zwölf Zeichen. Der Code prüfte aber `password.length() < 11` und ließ damit schon 11 Zeichen durch. Ich habe ihn auf `< 12` geändert (`PasswordPolicy.java:10`). Ohne diese Änderung hätte der Grenzwert-Test entweder den Fehler festgeschrieben oder wäre fehlgeschlagen. Falls 11 Zeichen doch gewollt sind, muss stattdessen das Javadoc angepasst werden. Dann ändere ich auch die beiden Längentests.

**Neue Testklasse** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 14 Tests:

- **`null` als Passwort:** wird abgelehnt. Das tötet die Negation von `password == null`.
- **Länge:** Genau 12 Zeichen werden angenommen, 11 Zeichen und ein leeres Passwort abgelehnt. Das tötet die Grenzwert-Mutation (`<` zu `<=`) und die Negation.
- **Ziffer und Großbuchstabe:** Je ein Test ohne Ziffer, ohne Großbuchstabe und ohne beides. Das tötet die Negationen in den Zeilen 17, 20 und 24.
- **Schleife:** Ein Test hat Ziffer und Großbuchstabe ganz am Ende. Andere Tests erreichen die Schleife ebenfalls, deshalb sterben `<=` (wirft eine Exception) und `i--` an der Schleifenbedingung.
- **Benutzername:**
  - Ist er im Passwort enthalten, wird das Passwort abgelehnt, auch bei anderer Groß- und Kleinschreibung.
  - Ist er nicht enthalten, wird es angenommen.
  - Bei `null` oder leerem Namen wird es ebenfalls angenommen.

  Das tötet die Negationen von `userName == null`, `isEmpty()` und `contains`.
- **Rückgabewerte:** Weil es sowohl Tests mit erwartetem `true` als auch mit `false` gibt, sterben die `true`- und `false`-Mutanten an allen drei `return`s.

Sollte im Bericht noch ein Mutant überleben, passe ich die Tests in der nächsten Runde gezielt an.
