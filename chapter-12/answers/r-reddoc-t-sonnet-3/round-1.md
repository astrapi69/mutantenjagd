Die Suite bleibt rot, bis der Fehler in `PasswordPolicy` behoben ist. PIT läuft erst, wenn die Suite grün ist.

**Ursache:** `PasswordPolicy.java:10` prüft `password.length() < 11`. Die Doku verlangt aber mindestens zwölf Zeichen, also muss dort `< 12` stehen. `rejectsElevenCharacters` schlägt deshalb zu Recht fehl. Ich habe den Test nicht abgeschwächt, weil er sonst den Fehler festschreiben würde. Die Änderung in `src/main` darf ich nicht machen. Mit `< 12` wird die Suite grün.

**Neue Tests in `PasswordPolicyTest`:**
- `rejectsWithoutDigitAndWithoutUpperCase`: weder Ziffer noch Großbuchstabe
- `acceptsDigitAndUpperCaseAtTheEnd`: Ziffer und Großbuchstabe stehen am Ende
- `acceptsDigitAndUpperCaseAtTheStart`: Ziffer und Großbuchstabe stehen am Anfang
- `acceptsLongPassword`: Passwort länger als zwölf Zeichen
- `rejectsEmptyPassword`: leeres Passwort
- `rejectsWhenUserNameEqualsPasswordPartAtStart`: Benutzername steht am Anfang des Passworts

Ob damit alle Mutanten getötet werden, weiß ich noch nicht, denn ich konnte weder Tests noch PIT ausführen. Die Grenzfälle bei 11 und 12 Zeichen, die Prüfungen auf Ziffer und Großbuchstabe sowie die Benutzername-Prüfung (leer, `null`, Groß-/Kleinschreibung) sind abgedeckt. Den PIT-Bericht brauche ich nach der Korrektur von Zeile 10, um den Rest zu beurteilen.
