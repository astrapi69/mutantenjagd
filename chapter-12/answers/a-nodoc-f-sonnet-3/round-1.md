Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, weder die Tests noch PIT. Ob wirklich alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

Im Projekt gab es bisher keine Tests, die Klasse war also komplett ungetestet. Die neuen Tests decken diese Fälle ab:

- **Passwort null:** wird abgelehnt.
- **Länge:** 10 Zeichen werden abgelehnt, 11 akzeptiert. Das tötet Mutanten an der Grenze `< 11`.
- **Ziffer und Großbuchstabe:** Sie stehen am Anfang und am Ende des Passworts, sodass Mutanten an der Schleife auffallen. Fehlt die Ziffer, der Großbuchstabe oder beides, wird abgelehnt.
- **Benutzername null oder leer:** Das Passwort wird akzeptiert.
- **Benutzername im Passwort enthalten:** Das Passwort wird abgelehnt.
- **Groß-/Kleinschreibung:** Sie wird bei Passwort und Benutzername einzeln geprüft (`BOB` im Passwort bei Benutzername `bob` und umgekehrt). Das tötet Mutanten, die ein `toLowerCase()` entfernen.

Ich habe die `pom.xml` nicht geändert.
