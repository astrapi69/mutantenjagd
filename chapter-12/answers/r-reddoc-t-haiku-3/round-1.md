Ich habe `PasswordPolicyTest.java` erweitert. Die Pipeline wird aber nach dieser Änderung weiterhin rot bleiben, weil der Fehler in der Klasse selbst liegt.

**Blocker:** In `src/main/.../PasswordPolicy.java:10` steht `password.length() < 11`. Laut Javadoc sind mindestens zwölf Zeichen verlangt. Solange das so bleibt, schlägt `rejectsElevenCharacters` fehl, und PIT startet gar nicht, weil er eine grüne Suite verlangt. Der Fix ist eine einzige Zeile: `< 12`. Das darf ich nicht selbst ändern, weil ich nur unter `src/test/java` schreiben soll. Den Test habe ich nicht abgeschwächt, er beschreibt die Spezifikation korrekt.

**Was ich geändert habe:** Nur `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Ich habe 9 Tests ergänzt und den vorhandenen unverändert gelassen:
- Grenzfälle: leeres Passwort, 10 Zeichen, sehr kurzes aber gültiges Muster (`Ab1`), langes gültiges Passwort
- Ziffer/Großbuchstabe: Ziffer nur bei Sonderzeichen fehlend, Großbuchstabe an beliebiger Position
- Benutzername: `null`, Leerstring, ganzes Passwort als Benutzername, Groß-/Kleinschreibung in beide Richtungen

Diese Tests sollen Mutanten wie negierte Bedingungen, vertauschte `||`/`&&`, fehlende `toLowerCase`-Aufrufe, konstante Rückgabewerte und Grenzwertverschiebungen abdecken. Ob sie wirklich alle töten, weiß ich nicht. Ausgeführt habe ich nichts, und die Mutanten sind nur durch Lesen des Codes überlegt.

**Nächster Schritt:** Die `< 11`-Zeile in `src/main` auf `< 12` setzen. Dann sollten die Tests grün werden und PIT laufen. Den Mutationsbericht sehe ich erst in der nächsten Runde; falls einzelne Mutanten überleben, ergänze ich dort gezielt.
