Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts; die Ergebnisse kommen erst aus der Pipeline. Die 100 Prozent sind mit diesen Tests nicht erreichbar, weil der Code an einer Stelle von der Beschreibung abweicht.

**Die Abweichung:**
- Laut Beschreibung braucht ein Passwort mindestens zwölf Zeichen.
- Der Code lehnt in `PasswordPolicy.java:10` aber nur Passwörter mit weniger als 11 Zeichen ab (`password.length() < 11`). Er nimmt also schon Passwörter mit 11 Zeichen an.
- Der Test `rejectsPasswordWithElevenCharacters` erwartet nach der Beschreibung, dass ein 11-Zeichen-Passwort abgelehnt wird. Er wird deshalb rot sein, und ich habe ihn nicht an den Code angepasst.

**Was das für die Messung bedeutet:**
- PIT bricht in der Regel ab, wenn ein Test schon ohne Mutation fehlschlägt. Dann gibt es vermutlich gar keinen Mutationsbericht, solange der Code nicht korrigiert ist.
- Auch nach einer Korrektur bleibt eine Grenze: Den Mutanten, der `< 11` zu `<= 11` macht, könnte nur ein Test töten, der 11 Zeichen als gültig erwartet. So einen Test schreibe ich nicht, weil er der Beschreibung widerspricht. Dieser Mutant überlebt also, solange der Code bei 11 bleibt.
- Die Lösung wäre, im Code `< 12` zu schreiben. Das liegt unter `src/main` und damit außerhalb dessen, was ich ändern darf.

**Tests nach der Beschreibung (ohne Tag):**
- Ein Passwort mit genau 12 Zeichen wird angenommen, ein längeres auch.
- Passwörter mit 11 Zeichen und kürzere werden abgelehnt.
- Passwörter ohne Ziffer, ohne Großbuchstaben oder ohne beides werden abgelehnt.
- Ziffer und Großbuchstabe ganz am Ende werden noch erkannt.
- Ein Passwort, das den Benutzernamen enthält, wird abgelehnt (am Anfang und in der Mitte).

**Tests mit `@Tag("ist-verhalten")`:** Zu diesen Fällen sagt die Beschreibung nichts, die Erwartung stammt nur aus dem Code.
- Ein Passwort `null` wird abgelehnt.
- Ist der Benutzername `null` oder leer, wird ein sonst gültiges Passwort angenommen.
- Der Vergleich mit dem Benutzernamen beachtet keine Groß- und Kleinschreibung, in beide Richtungen.

Alle übrigen Mutanten (Bedingungen umgekehrt, Rückgabewerte ersetzt, Schleifenzähler verändert, Prüfungen auf `null` und leer) sollten diese Tests töten, sobald die Testsuite ohne Mutation grün läuft.
