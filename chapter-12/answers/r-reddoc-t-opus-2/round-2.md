Ich habe wieder keine Datei geändert. Der Bericht ist derselbe wie beim Ausgangsstand, weil der Fehler im Produktionscode noch da ist: `PasswordPolicy.java:10` prüft weiterhin auf `password.length() < 11`.

Solange das so bleibt, schlägt `rejectsElevenCharacters` zu Recht fehl. PIT startet nicht, weil es eine grüne Testsuite braucht. Mit Änderungen nur unter `src/test/java` bekomme ich das nicht ehrlich grün. Ich müsste den Test entweder an den Fehler anpassen oder abschalten. Dann sähen die 100 Prozent gut aus, obwohl Passwörter mit elf Zeichen weiterhin durchgehen, was laut Javadoc nicht sein darf.

Weitere Runden mit unverändertem Code bringen dasselbe Ergebnis. Es geht nur mit einer dieser Entscheidungen von dir:

1. **Empfohlen:** Du änderst Zeile 10 in `password.length() < 12` oder erlaubst mir, das zu tun. Nach meiner Durchsicht sollten die vorhandenen 8 Tests dann alle Mutanten töten. Bestätigen kann das nur die Pipeline. Bleibt etwas übrig, ergänze ich gezielt Tests.
2. Du willst ausdrücklich, dass die Tests das jetzige Verhalten mit elf Zeichen festschreiben, etwa weil die Javadoc veraltet ist. Dann passe ich den Test an. Dabei sollte aber auch die Javadoc korrigiert werden.

Wenn du mir eine der beiden Varianten bestätigst, setze ich sie in der nächsten Runde um.
