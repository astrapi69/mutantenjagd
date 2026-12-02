Ich habe nur `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` geändert. Ausgeführt habe ich nichts, die Pipeline muss die Ergebnisse bestätigen.

**Ursache des Fehlschlags:** `rejectsElevenCharacters` war falsch. Die Klasse lehnt erst Passwörter unter 11 Zeichen ab, `"Abcdefghij1"` hat 11 Zeichen und wird also akzeptiert. Dadurch bricht der Testlauf ab, und PIT startet gar nicht erst.

**Änderungen:**
- **Grenzwert:** `rejectsElevenCharacters` ist ersetzt durch `rejectsTenCharacters` (10 Zeichen, abgelehnt) und `acceptsElevenCharacters` (11 Zeichen, akzeptiert). Damit überleben keine Grenzmutanten von `< 11`.
- **Null-Passwort mit Benutzername:** `rejectsNullPasswordWithUserName` fängt Mutationen der Null-Prüfung ab.
- **Ziffern und Großbuchstaben:** `rejectsWithoutDigitAndUpperCase` deckt die `||`-zu-`&&`-Mutation ab. Außerdem gibt es `acceptsWhenUpperCaseIsLastCharacter` und `acceptsWhenDigitIsLastCharacter`, die Schleifenmutationen wie `i < length - 1` erkennen.
- **Benutzername:** `rejectsWhenUserNameEqualsPasswordIgnoringCase` prüft den Fall, dass Benutzername und Passwort gleich sind (ohne Groß-/Kleinschreibung).

Alle bestehenden, korrekten Tests bleiben unverändert. Insgesamt sind es jetzt 14 Tests.

**Erwartung:** Nach meiner Analyse sollten alle Mutanten in `accepts` erkannt werden, weil jede Verzweigung, jeder Grenzwert und jeder Methodenaufruf durch mindestens einen Test mit erwartetem Ergebnis geprüft wird. Ich bin mir aber nicht sicher, ob PIT 1.30.2 keine äquivalenten Mutanten meldet, die sich nicht töten lassen. Falls der Bericht Überlebende zeigt, schicke ich mir die Mutanten-Liste und ergänze gezielt Tests.
