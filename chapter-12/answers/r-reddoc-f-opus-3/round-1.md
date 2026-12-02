Ich habe den Fehler im Produktivcode behoben, nicht im Test. Ausführen konnte ich nichts; ob die Tests grün sind und PIT 100 % meldet, zeigt erst der nächste Bericht der Pipeline.

**Ursache:** In `PasswordPolicy.java:10` stand `password.length() < 11`. Damit wurden schon Passwörter mit elf Zeichen akzeptiert. Laut Javadoc sind mindestens zwölf Zeichen nötig. Der Test `rejectsElevenCharacters` war also richtig und hat einen echten Fehler gefunden. Ich habe die Bedingung auf `< 12` geändert. Die Tests sind unverändert.

**Erwartung für PIT:** Ich bin die Mutationen der Standardgruppe von PIT Zeile für Zeile durchgegangen. Nach meiner Analyse tötet die bestehende Suite jede davon:

- **Längengrenze (Zeile 10):** Die Paare 11/12 Zeichen (`rejectsElevenCharacters` / `acceptsTwelveCharacters`) töten den Grenzwert-Mutanten `<=` und die Negation. `rejectsNull` tötet die Mutanten an `== null` und am `return false`.
- **Schleife (Zeile 15):** `<=` und `i--` führen zu `StringIndexOutOfBoundsException`. Mit negierter Bedingung läuft die Schleife gar nicht und die Methode liefert `false`, was `acceptsTwelveCharacters` erkennt.
- **`isDigit`/`isUpperCase` negiert:** Das töten `rejectsWithoutDigit` und `rejectsWithoutUpperCase`.
- **Zeile 24:** Beide Negationen und `return true` werden durch die Tests für den gültigen Fall und für die fehlende Ziffer getötet.
- **Benutzername (Zeile 27–28):** Mutationen an `== null`, `isEmpty`, `contains` und den Rückgabewerten töten `acceptsWithEmptyUserName`, `rejectsWhenUserNameIsContainedIgnoringCase` und `acceptsWhenUserNameIsNotContained`. Würde man eines der `toLowerCase()` entfernen, würde der Test mit gemischter Schreibweise (`"xxAlicexxxx1"` / `"aLICE"`) das ebenfalls erkennen.

Bleibt im Bericht ein Mutant übrig, ergänze ich gezielt einen Test dafür.
