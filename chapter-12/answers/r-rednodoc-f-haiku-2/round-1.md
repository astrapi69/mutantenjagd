Ich habe die Klasse und die Tests geändert, aber nichts ausgeführt, weil ich hier keine Tests, Maven oder PIT starten kann. Das Ergebnis muss die Pipeline bestätigen.

**Änderungen**

1. **`PasswordPolicy.java`**: Der Fehler war die Schwelle `< 11`. Die Spezifikation verlangt 12 Zeichen, deshalb habe ich sie als Konstante `MIN_LENGTH = 12` gesetzt. Damit sollte `rejectsElevenCharacters` wieder grün werden, und PIT startet ohne den Abbruch „did not pass without mutation“.

2. **`PasswordPolicyTest.java`**: Ich habe die bestehenden Tests unverändert gelassen und 9 neue ergänzt. Sie decken die Stellen ab, an denen PIT typischerweise mutiert:
   - **Leeres Passwort** und **mehr als 12 Zeichen**: Grenzmutanten bei `length()` (z. B. `==` statt `<`).
   - **Ziffer ohne Großbuchstaben** (`abcdefghijk12`): Negation der `!digit || !upperCase`-Prüfung.
   - **Ziffer und Großbuchstabe nur am Ende bzw. nur am Anfang**: Schleifenmutanten und Negationen der Zeichenprüfungen.
   - **Benutzername in Großbuchstaben im Passwort** (`XXALICEXXXX1`) und **Passwort gleich Benutzername**: Mutanten an `toLowerCase()`/`contains`.

**Was ich geprüft habe**

Ich bin die Default-Mutatoren von PIT für diese Klasse durchgegangen: Negation von `==`, `!=`, `<`, Grenzverschiebung `<` → `<=`, Änderung von `i++`, Ersetzen von `true`/`false`/`null` bei Rückgaben, Negation von `isDigit`/`isUpperCase` und der `userName`-Prüfung. Für jede gibt es mindestens einen Test, der sie tötet. Ob das tatsächlich stimmt, zeigt erst der PIT-Bericht.

**Offen**

- Die Pipeline muss die Tests und PIT ausführen. Die Zahl der getöteten Mutanten kann ich erst mit ihrem Bericht bestätigen.
- Falls PIT einzelne Mutanten überlebt, nenne ich sie dann mit Zeilen. Ich vermute aber keine, weil die Klasse nur wenige Verzweigungen hat.
