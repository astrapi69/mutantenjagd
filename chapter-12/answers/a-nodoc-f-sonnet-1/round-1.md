Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, ob alle Mutanten getötet werden, zeigt also erst der PIT-Bericht der Pipeline.

Die Tests decken diese Fälle ab:
- **Längengrenze:** `null`, 10 Zeichen (abgelehnt), 11 und 12 Zeichen (akzeptiert) sowie kurze Passwörter ohne Benutzernamen.
- **Ziffer und Großbuchstabe:** Ziffer fehlt, Großbuchstabe fehlt, beides fehlt, beides am Anfang oder am Ende des Passworts. Damit werden Fehler in der Schleife und in den Flags erkannt.
- **Benutzername:** `null` und leer sind erlaubt. Ist der Name im Passwort enthalten, wird abgelehnt, und zwar unabhängig von der Groß- und Kleinschreibung. Ist er nicht enthalten, wird akzeptiert.

Falls PIT nach dem Lauf noch überlebende Mutanten meldet, schick mir den Bericht, dann ergänze ich gezielt Tests dafür.
