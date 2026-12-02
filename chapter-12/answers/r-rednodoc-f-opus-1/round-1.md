Ich habe eine Zeile im Produktivcode geändert. Ob die Suite damit grün ist und alle Mutanten getötet werden, zeigt erst der nächste Pipeline-Bericht, denn ausführen konnte ich hier nichts.

**Grund für die Änderung:** Der Test `rejectsElevenCharacters` war rot, weil ein 11-stelliges Passwort akzeptiert wurde. Die Tests verlangen mindestens 12 Zeichen: `rejectsElevenCharacters` und `acceptsTwelveCharacters` stehen genau an dieser Grenze. Der Code prüfte aber `< 11`. Ich habe deshalb den Code an die Tests angepasst und nicht umgekehrt.

In `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java:6` steht jetzt `password.length() < 12` statt `< 11`.

**Entscheidung für dich:** Falls 11 Zeichen in Wirklichkeit erlaubt sein sollen, ist diese Änderung falsch. Dann müssten stattdessen die beiden Längentests auf 10 und 11 Zeichen umgestellt werden. Das würde die Regel ändern, sag mir also bitte, welche Länge gilt.

**Erwartung für PIT:** Mit `< 12` sollten die bestehenden 8 Tests nach meiner Durchsicht jeden Mutanten mit PITs Standard-Mutatoren töten, deshalb habe ich keine Tests hinzugefügt.
- **Längengrenze:** `<` wird zu `<=` oder `>=`. Das fangen `acceptsTwelveCharacters` und die Tests auf gültige Passwörter.
- **`null`-Prüfungen:** Wird eine `null`-Prüfung umgedreht, gibt es mit `rejectsNull` eine NullPointerException. Das gilt sowohl für `password` als auch für `userName`.
- **Schleife:** Grenze, umgedrehte Bedingung und `i--` führen entweder zu einer Exception oder dazu, dass ein gültiges Passwort abgelehnt wird.
- **`isDigit`, `isUpperCase`, `!digit`, `!upperCase`:** Diese Mutanten fangen `rejectsWithoutDigit`, `rejectsWithoutUpperCase` und die Tests auf gültige Passwörter.
- **`isEmpty` und `contains`:** Diese Mutanten fangen `acceptsWithEmptyUserName` und `rejectsWhenUserNameIsContainedIgnoringCase`.
- **Rückgabewerte:** Werden sie durch `true` oder `false` ersetzt, schlägt jeweils ein Test fehl.

Falls die Pipeline doch noch überlebende Mutanten meldet, ergänze ich gezielt Tests.
