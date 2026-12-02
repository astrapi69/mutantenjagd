Ich habe die Mutanten nicht gemessen, weil ich hier nichts ausführen kann. Die Änderungen sind so gewählt, dass die Pipeline den Lauf grün bekommen sollte. Ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht.

**Änderungen**

1. **Fehler im Code behoben:** `PasswordPolicy.java:10` prüfte `password.length() < 11`. Die Javadoc und der Test `acceptsTwelveCharacters` verlangen zwölf Zeichen, daher ist die Grenze jetzt `< 12`. Das war die Ursache des roten Testlaufs und des PIT-Abbruchs ("did not pass without mutation").

2. **Tests erweitert** (`PasswordPolicyTest.java`, 8 auf 23 Tests), damit PIT an jeder Bedingung eine Abweichung bemerkt:
   - **Null-Eingaben:** Passwort `null` mit und ohne Benutzername, `null` als Benutzername.
   - **Längengrenze:** 10, 11, 12, 13 und 17 Zeichen.
   - **Ziffernprüfung:** Ziffer am Anfang, in der Mitte, fehlend.
   - **Großbuchstabenprüfung:** am Ende, fehlend, nur Großbuchstaben ohne Ziffer, fehlend mit fehlender Ziffer. Damit werden die `||`-Verknüpfungen in Zeile 24 abgedeckt.
   - **Benutzernamenprüfung:** am Anfang, am Ende, Passwort gleich Benutzername, Großgeschriebenes Passwort, Teilübereinstimmung (`alice` vs. `alicia`), leerer Benutzername.

**Was noch offen ist:** Ob alle Mutanten getötet werden, zeigt der PIT-Bericht. Falls Mutanten überleben, ist mein wahrscheinlichster Kandidat eine Negation oder ein Konstantenwechsel in den `isDigit`/`isUpperCase`-Schleifen, die von den vorhandenen Eingaben nicht unterschieden werden. Ich würde dann anhand der Mutantenliste gezielt nachschärfen.
