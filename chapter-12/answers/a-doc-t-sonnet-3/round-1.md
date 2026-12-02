Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, daher weiß ich nicht, ob die Tests laufen oder ob PIT 100 % erreicht. Die Tests habe ich nur anhand des Codes auf die einzelnen Mutanten hin ausgelegt.

Sie decken diese Punkte ab:
- **Passwort `null`:** wird abgelehnt, mit und ohne Benutzername.
- **Länge:** Es gibt Fälle mit 10, 11 und 12 Zeichen sowie sehr kurze Passwörter.
- **Ziffer und Großbuchstabe:** Jede Pflichtbedingung hat einen eigenen Fall, dazu ein Fall ohne beides. Ziffer und Großbuchstabe stehen mal am Anfang, mal am Ende.
- **Benutzername:** Getestet sind `null`, leer, enthalten und nicht enthalten. Die Groß- und Kleinschreibung wird getrennt für Passwort und Benutzername geprüft.

**Abweichung zwischen Javadoc und Code:** Das Javadoc verlangt mindestens 12 Zeichen. Der Code prüft aber `length() < 11` und akzeptiert damit schon 11 Zeichen. Um den Grenzwert-Mutanten (`<` zu `<=`) zu töten, muss ein Test das tatsächliche Verhalten festschreiben. Deshalb erwartet `lengthBoundary` für 11 Zeichen `true` und enthält einen Kommentar dazu. Wenn die Regel wirklich 12 Zeichen sein soll, ist das ein Fehler in `PasswordPolicy`. Dann müsste man den Code auf `< 12` ändern und die Erwartung im Test umdrehen. Den Code darf ich nicht ändern, deshalb habe ich das so gelassen.
