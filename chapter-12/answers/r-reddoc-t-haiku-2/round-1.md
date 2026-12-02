Die Tests sind angepasst, aber die Pipeline wird nicht grün, solange ein Fehler in `src/main` steht, den ich nicht beheben darf.

**Die Ursache liegt in `PasswordPolicy.java:10`:** Die Methode prüft `password.length() < 11`, die Javadoc und der Test `acceptsTwelveCharacters` verlangen aber zwölf Zeichen. Deshalb akzeptiert der Code `Abcdefghij1` (11 Zeichen), und `rejectsElevenCharacters` schlägt fehl. PIT bricht ab, weil die Suite nicht grün ist. Die Korrektur ist `< 12`. Das liegt außerhalb von `src/test/java`, daher habe ich es nicht angefasst. Den Test habe ich bewusst nicht auf das fehlerhafte Verhalten umgeschrieben.

**Was ich in `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` geändert habe:** Die bestehenden Tests sind unverändert. Ich habe 14 Tests ergänzt, damit PIT-Mutanten auffallen:

- **Null und leer:** `null`-Passwort mit und ohne Nutzername, leeres Passwort. Erwischt Negationen der Null-Prüfung und Rückgabewert-Mutanten.
- **Länge:** mehr als zwölf Zeichen akzeptiert. Erwischt Grenzwert-Mutanten in der Längenbedingung.
- **Ziffer und Großbuchstabe:** fehlt beides, nur Ziffern, Großbuchstabe am Ende. Erwischt Negationen der Schleifenbedingungen `isDigit` und `isUpperCase` sowie der `||`-Bedingung.
- **Nutzername:** am Anfang, am Ende, gleich wie das Passwort, länger als das Passwort, nur teilweise enthalten, `null` und leer. Erwischt Negationen von `userName == null`, `isEmpty()` und `contains`, dazu Rückgabewerte.

Ich habe die Tests nicht ausgeführt, weil ich hier nichts starten kann. Ich habe jeden neuen Test gegen den aktuellen Code durchgerechnet, sie sollten alle grün sein. Die Mutanten-Abdeckung ist eine Schätzung aus dem Code, PIT muss sie bestätigen.

**Offen:** Solange `< 11` in `PasswordPolicy.java:10` steht, schlägt `rejectsElevenCharacters` weiter fehl, und PIT läuft nicht. Nach der Korrektur auf `< 12` sollte der Test grün werden. Ein Grenzwert-Mutant `<=12` fällt dann durch `acceptsTwelveCharacters`. Die Pipeline muss das dann erneut messen.
