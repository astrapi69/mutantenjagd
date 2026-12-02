Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 15 Tests angelegt. Ausgeführt habe ich nichts. Ob wirklich 100 % der Mutanten getötet werden, zeigt erst der PIT-Bericht der Pipeline.

Was die Tests prüfen:

- **Mindestlänge:** Ein Passwort mit 10 Zeichen wird abgelehnt, eines mit genau 11 Zeichen angenommen. Das tötet die Mutanten, die `< 11` zu `<= 11` oder zu `>= 11` ändern. Ein `null`-Passwort wird abgelehnt.
- **Ziffer und Großbuchstabe:** Je ein Test ohne Ziffer, ohne Großbuchstaben und ohne beides. Damit fallen die negierten Bedingungen bei `isDigit`/`isUpperCase` und bei `!digit || !upperCase` auf.
- **Schleife:** Ziffer und Großbuchstabe stehen einmal ganz am Anfang und einmal ganz am Ende des Passworts. Die Mutanten `<=` statt `<` und `i--` statt `i++` werfen dann eine Exception, und der Test schlägt fehl.
- **Benutzername:**
  - Bei `null` und bei leerem Namen wird das Passwort angenommen. Ohne die `isEmpty`-Prüfung würde `contains("")` immer zutreffen, und der Test würde fehlschlagen.
  - Enthält das Passwort den Namen, wird es abgelehnt, auch wenn Passwort oder Name in einer anderen Groß-/Kleinschreibung stehen.
  - Ein Passwort ohne den Namen wird angenommen.
- **Rückgabewerte:** Weil manche Tests `true` und andere `false` erwarten, werden auch die Mutanten getötet, die einen festen Rückgabewert liefern.

Falls PIT trotzdem Mutanten als überlebend meldet, passe ich die Tests in der nächsten Runde anhand des Berichts an.
