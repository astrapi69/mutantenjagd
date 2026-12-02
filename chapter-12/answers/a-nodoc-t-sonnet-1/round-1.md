Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ob die Klasse damit auf 100 % getötete Mutanten kommt, weiß ich noch nicht, denn ich konnte weder Tests noch PIT ausführen. Das zeigt erst der Bericht der Pipeline.

Die Tests decken diese Fälle ab:
- **Länge:** Passwörter mit 10, 11 und 12 Zeichen. Damit fällt jeder Mutant an der Grenze `< 11`.
- **Passwort `null`:** wird abgelehnt.
- **Ziffer und Großbuchstabe:** Fehlt eines von beiden oder fehlen beide, wird das Passwort abgelehnt. Außerdem gibt es Passwörter, bei denen die Ziffer oder der Großbuchstabe nur an der ersten oder letzten Stelle steht. Das fängt Mutanten an der Schleifengrenze ab.
- **Benutzername `null` oder leer:** Das Passwort wird akzeptiert. Beim leeren Namen ist das nötig, weil `contains("")` immer wahr wäre.
- **Benutzername im Passwort:** Das Passwort wird abgelehnt, auch wenn die Groß- und Kleinschreibung zwischen Passwort und Namen abweicht. Ein Test deckt `toLowerCase` am Passwort ab, ein weiterer `toLowerCase` am Benutzernamen.
- **Anderer Benutzername:** Das Passwort wird akzeptiert.

Wenn im Bericht Mutanten überleben, schaue ich mir die genannten Zeilen an und ergänze gezielte Tests.
