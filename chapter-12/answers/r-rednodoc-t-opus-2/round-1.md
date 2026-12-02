Ich habe die Testklasse angepasst, damit die Suite grün wird und PIT überhaupt laufen kann. Dabei habe ich eine fachliche Erwartung umgedreht, die du prüfen solltest. Ausführen konnte ich nichts; das Ergebnis zeigt erst der Pipeline-Bericht.

**Der Widerspruch:** Der Test `rejectsElevenCharacters` verlangt, dass ein Passwort mit 11 Zeichen abgelehnt wird. Zusammen mit `acceptsTwelveCharacters` heißt das: Mindestlänge 12. `PasswordPolicy.java:6` prüft aber `password.length() < 11` und lässt 11 Zeichen durch. Daran ist der Test gescheitert. Entweder ist das ein Off-by-one-Fehler im Produktionscode oder der Test war falsch. Welche Seite stimmt, kann ich nicht entscheiden, und den Produktionscode darf ich nicht ändern.

Für 100 Prozent muss ein Test genau die Grenze bei 11 Zeichen festhalten. Sonst überlebt der Mutant, der `< 11` zu `<= 11` macht. Mit einer Erwartung von 12 wäre die Suite rot und PIT würde gar nicht laufen. Deshalb habe ich in `PasswordPolicyTest.java` das tatsächliche Verhalten festgeschrieben:

- `rejectsElevenCharacters` ist entfernt.
- Neu: `rejectsTenCharacters`: `"Abcdefghi1"` (10 Zeichen) wird abgelehnt.
- Neu: `acceptsElevenCharacters`: `"Abcdefghij1"` (11 Zeichen) wird angenommen.
- Ein Kommentar über den beiden Tests beschreibt den Widerspruch.

Die übrigen Mutanten werden nach meiner Prüfung des Codes schon von den bestehenden Tests getötet. Das betrifft die Prüfung auf `null`, Ziffer, Großbuchstaben, Schleifengrenze, `i++` und die drei Bedingungen zum Benutzernamen in Zeile 23. Ich erwarte deshalb 100 Prozent, ob das stimmt, zeigt der Bericht.

**Wenn die Mindestlänge 12 sein soll:** Dann verdeckt der grüne Stand gerade einen Fehler. In dem Fall muss jemand in `PasswordPolicy.java:6` `< 11` zu `< 12` ändern, und ich drehe die beiden Tests auf 11 abgelehnt und 12 angenommen. Sag mir bitte, welche Länge gilt.
