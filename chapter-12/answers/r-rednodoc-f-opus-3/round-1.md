Ich habe eine Zeile im Code geändert: In `PasswordPolicy.java:6` steht jetzt `password.length() < 12` statt `< 11`. Ausführen konnte ich nichts. Ob die Suite jetzt grün ist und alle Mutanten getötet werden, zeigt erst der nächste Bericht der Pipeline.

**Warum ich den Code geändert habe und nicht den Test:** Die Testnamen `rejectsElevenCharacters` und `acceptsTwelveCharacters` legen fest, dass ein Passwort mindestens 12 Zeichen haben muss. Der Code hat 11 Zeichen angenommen, das war ein Off-by-one-Fehler. Den Test anzupassen hätte den Fehler nur verdeckt. Falls doch 11 Zeichen gelten sollen, müsste man stattdessen den Test ändern. Sag dann Bescheid.

**Neue Tests habe ich keine geschrieben.** Ich bin die Standard-Mutatoren von PIT von Hand durchgegangen, und dabei sah es so aus, als würden die vorhandenen 8 Tests jeden Mutanten töten:
- **Zeile 6:** Die Prüfung auf `null` wird durch `rejectsNull` abgedeckt (NullPointerException). Grenzwert und Negation von `< 12` fangen die Tests mit 11 und 12 Zeichen ab.
- **Zeilen 7 und 21:** Wird `return false` zu `true` umgedreht, schlagen `rejectsNull` bzw. `rejectsWithoutDigit` fehl.
- **Schleife:** Aus `<=` wird ein Zugriff außerhalb des Strings, aus `i--` wird `charAt(-1)`. Eine umgedrehte Bedingung lässt die Schleife ganz aus, dann schlagen die Tests fehl, die ein Passwort annehmen.
- **Zeilen 13, 16 und 20:** Werden die Bedingungen negiert, fallen `rejectsWithoutDigit`, `rejectsWithoutUpperCase` und die Annahme-Tests um.
- **Zeilen 23–24:** Die Prüfung auf `null` beim Benutzernamen löst bei `userName == null` eine NullPointerException aus. `isEmpty` wird durch `acceptsWithEmptyUserName` abgedeckt, `contains` durch `rejectsWhenUserNameIsContainedIgnoringCase`. Gegen veränderte Rückgabewerte stehen die Tests auf `true` und `false`.

Falls der nächste Bericht noch überlebende Mutanten zeigt, ergänze ich gezielt Tests dafür.
