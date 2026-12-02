Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt ist noch nichts, ob es 100 Prozent werden, zeigt erst der PIT-Bericht der Pipeline.

**Code und Javadoc widersprechen sich.** Laut Javadoc braucht ein Passwort mindestens zwölf Zeichen. Der Code prüft aber `password.length() < 11` (`PasswordPolicy.java:10`) und akzeptiert damit schon elf Zeichen. Um den Grenzwert-Mutanten (`< 11` → `<= 11`) zu töten, muss ein Test prüfen, dass genau elf Zeichen akzeptiert werden. Dieser Test hält also den Fehler fest. Ich habe ihn `currentlyAcceptsPasswordWithElevenCharacters` genannt und kommentiert. Ohne ihn bleibt dieser eine Mutant am Leben.

Ich darf `src/main` nicht ändern, deshalb bleibt die Entscheidung bei dir. Wenn zwölf die richtige Grenze ist, wird die Bedingung zu `< 12`. Dann stellst du diesen Test auf `assertFalse` um, und `acceptsPasswordWithTwelveCharacters` wird der neue Grenzfall.

**Welche Mutanten die Tests töten sollen:**
- **Länge:** Ein `null`-Passwort, 10 Zeichen und 11 Zeichen töten die Mutanten an der Null-Prüfung, an der Grenze und an der umgedrehten Bedingung. Sie töten auch den Mutanten, der `return false` zu `true` macht.
- **Schleife:** Jedes gültige Passwort tötet die Mutanten, die die Schleife umdrehen, über ihr Ende hinauslaufen lassen oder `i++` ändern. Diese Mutanten liefern dann `false` oder werfen eine Exception.
- **Ziffer und Großbuchstabe:** Je ein Passwort ohne Ziffer und eins ohne Großbuchstaben töten die umgedrehten `isDigit`- und `isUpperCase`-Prüfungen und die Mutanten in Zeile 24 und 25.
- **Benutzername:** Getestet sind `null`, ein leerer Name, ein enthaltener Name (Groß- und Kleinschreibung in beide Richtungen) und ein nicht enthaltener Name. Das deckt die drei umgedrehten Bedingungen in Zeile 27–28 und die Mutanten am Rückgabewert ab.

Schick mir den PIT-Bericht, falls noch ein Mutant überlebt.
