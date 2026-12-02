Ich habe `PasswordPolicyTest` unter `src/test/java/io/github/astrapi69/mutantenjagd/password/` angelegt. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob wirklich 100 Prozent der Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

Die Tests decken diese Fälle ab:
- **Passwort null:** wird abgelehnt, mit und ohne Benutzernamen.
- **Länge:** 10 Zeichen werden abgelehnt, 11 und 12 akzeptiert. Der leere String wird ebenfalls abgelehnt.
- **Ziffer und Großbuchstabe:** Fehlt eines von beiden oder fehlen beide, wird das Passwort abgelehnt. Die Zeichen stehen auch ganz am Anfang oder Ende, damit Änderungen an den Schleifengrenzen auffallen.
- **Benutzername null oder leer:** Das Passwort wird akzeptiert.
- **Benutzername enthalten:** Das Passwort wird abgelehnt. Das gilt unabhängig von der Groß- und Kleinschreibung, getrennt geprüft für Passwort und Benutzername.
- **Benutzername nicht enthalten:** Das Passwort wird akzeptiert.

Der Test setzt voraus, dass `junit-jupiter` in der `pom.xml` als Abhängigkeit steht. Das habe ich nicht geprüft.
