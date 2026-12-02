Ich habe eine neue Testklasse angelegt: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. An `PasswordPolicy` habe ich nichts geändert.

Ich konnte nichts ausführen, daher ist das Ergebnis noch nicht gemessen. Die Tests sind so angelegt, dass sie die typischen PIT-Mutatoren erkennen sollten:

- **Längengrenze** (`< 11`): Länge 10 wird abgelehnt, Länge 11 akzeptiert. Das fängt `<`→`<=` und Negation ab.
- **Null-Passwort und Leerstring**: fangen die Mutanten an `password == null` ab.
- **Ziffernprüfung**: Passwörter mit Großbuchstaben, aber ohne Ziffer, werden abgelehnt. Das fängt Negation von `isDigit` und das Entfernen der Bedingung ab.
- **Großbuchstabenprüfung**: Passwörter mit Ziffer, aber ohne Großbuchstaben, werden abgelehnt. Das fängt Negation von `isUpperCase` und das Entfernen der Bedingung ab.
- **`!digit || !upperCase`**: Je ein Fall, in dem nur eine der beiden Bedingungen fehlt, plus ein gültiger Fall.
- **Benutzername**: null, leer, nicht enthalten (akzeptiert) und enthalten (abgelehnt), groß-/kleinschreibungsunabhängig. Das deckt `userName == null`, `isEmpty()` und `!contains(...)` in beiden Richtungen ab.
- **Rückgabewerte** (true/false): Jede `return`-Anweisung hat mindestens einen Test, der genau diesen Wert erwartet.
- **Schleife** (`i++`, `i < length()`): Jedes gültige Passwort durchläuft die Schleife vollständig, daher fällt eine Änderung dort als Fehler oder Fehlschlag auf.

Die Pipeline-Ausgabe zeigt, ob noch Mutanten überleben. Wenn ja, schicke mir den PIT-Bericht (`target/pit-reports/`), dann ergänze ich gezielt die fehlenden Fälle.
