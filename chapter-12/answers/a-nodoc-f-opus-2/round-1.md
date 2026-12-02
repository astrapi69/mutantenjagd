Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` neu angelegt. Ausführen konnte ich hier nichts. Ob wirklich 100 Prozent der Mutanten getötet werden, zeigt erst der PIT-Bericht aus der Pipeline. `PasswordPolicy` und die `pom.xml` habe ich nicht geändert.

Die Tests zielen auf die Mutanten, die PIT mit seinen Standard-Mutatoren in `PasswordPolicy` erzeugt:

- **Länge:** Ein gültiges Passwort mit genau 11 Zeichen muss angenommen werden, eines mit 10 Zeichen abgelehnt. Das tötet die Mutanten, die die Grenze `< 11` verschieben oder umkehren.
- **`null` als Passwort:** Wird die Prüfung umgekehrt, wirft der Code eine NPE statt `false` zu liefern. Der Test schlägt dann fehl, der Mutant ist getötet.
- **Ziffer und Großbuchstabe:** Je ein Test ohne Ziffer und einer ohne Großbuchstaben muss abgelehnt werden. Zwei gültige Passwörter, bei denen Ziffer und Großbuchstabe ganz am Anfang bzw. ganz am Ende stehen, decken die Mutanten der Schleife und der beiden Prüfungen ab.
- **Benutzername:** Bei `null` und bei leerem Namen muss das Passwort angenommen werden. Wenn die `isEmpty`-Prüfung umgekehrt wird, ist `contains("")` immer wahr, und das Passwort wird fälschlich abgelehnt.
- **Groß- und Kleinschreibung:** Das Passwort `"Hallo1Anna2x"` mit dem Benutzernamen `"ANNA"` muss abgelehnt werden. Das klappt nur, wenn beide Seiten kleingeschrieben verglichen werden. Fehlt einer der beiden `toLowerCase`-Aufrufe, schlägt der Test fehl.
- **Name nicht enthalten:** Ein gültiges Passwort ohne den Benutzernamen muss angenommen werden. Diese Annahme-Tests töten auch die Mutanten, die einen festen Rückgabewert `true` oder `false` erzwingen.

Falls PIT noch überlebende Mutanten meldet, ergänze ich die Tests anhand des Berichts in der nächsten Runde.
