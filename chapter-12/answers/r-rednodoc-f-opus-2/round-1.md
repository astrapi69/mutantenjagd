Ich habe einen Fehler im Code von `PasswordPolicy` korrigiert und einen Test ergänzt. Ausführen konnte ich hier nichts; ob die Suite grün ist und alle Mutanten getötet werden, zeigt erst der nächste Bericht der Pipeline.

**Fehler im Code:** In `PasswordPolicy.java:6` stand `password.length() < 11`. Damit wurden Passwörter mit 11 Zeichen angenommen, obwohl der Test `rejectsElevenCharacters` sie ablehnen soll. Die Tests verlangen übereinstimmend mindestens 12 Zeichen, deshalb steht dort jetzt `< 12`. Ich habe also den Code korrigiert, nicht den Test. Falls eigentlich 11 Zeichen reichen sollen, müssten stattdessen die beiden Tests zur Länge angepasst werden.

**Neuer Test:** `acceptsDigitAndUpperCaseInTheMiddle` prüft ein Passwort, in dem Großbuchstabe und Ziffer in der Mitte stehen. So wird auch geprüft, dass die Schleife wirklich das ganze Passwort durchläuft.

**Erwartete Mutanten (Standard-Mutatoren von PIT):** Nach meiner Durchsicht sollte jeder Mutant von einem Test erkannt werden:
- **Längengrenze:** Wird `< 12` zu `<= 12` oder umgedreht, schlagen `acceptsTwelveCharacters` bzw. `rejectsElevenCharacters` fehl.
- **Null-Prüfungen:** Umgedrehte Prüfungen auf `null` führen zu einer NullPointerException oder zu einem falschen Ergebnis, das ein Test bemerkt.
- **Schleife:** Mutationen an Grenze oder Zähler führen zu einer Exception, oder die Schleife läuft gar nicht und das Passwort wird abgelehnt.
- **Prüfung auf Ziffer und Großbuchstabe:** Umgedrehte Prüfungen fallen bei `rejectsWithoutDigit` bzw. `rejectsWithoutUpperCase` auf.
- **Prüfung auf den Benutzernamen:** `acceptsWithEmptyUserName`, `rejectsWhenUserNameIsContainedIgnoringCase` und `acceptsWhenUserNameIsNotContained` decken die umgedrehten Bedingungen ab.
- **Rückgabewerte:** Wird ein Ergebnis fest durch `true` oder `false` ersetzt, schlägt jeweils ein Test fehl.
