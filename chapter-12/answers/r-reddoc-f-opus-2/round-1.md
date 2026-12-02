Ich habe die Prüfung in `PasswordPolicy.java:10` von `password.length() < 11` auf `< 12` geändert. Die Tests habe ich nicht angefasst, denn `rejectsElevenCharacters` beschreibt genau die Regel aus dem Javadoc. Ausführen konnte ich hier nichts; ob die Suite grün ist und PIT 100 % meldet, zeigt erst der nächste Pipeline-Bericht.

Ich gehe von Folgendem aus:

- **Tests:** Ein Passwort mit elf Zeichen wird jetzt abgelehnt, also müssten alle acht Tests durchlaufen.
- **Mutanten:** Ich habe die PIT-Standard-Mutatoren im Kopf für jede Zeile durchgespielt und erwarte, dass die vorhandenen Tests alle erkennen:
  - **Längenprüfung:** Die Grenzmutation (`<=` statt `<`) fängt `acceptsTwelveCharacters`, eine umgedrehte Bedingung fangen die Tests mit gültigen Passwörtern ab. Eine umgedrehte `null`-Prüfung führt zu einer Exception, die `rejectsNull` auslöst.
  - **Schleife:** Mutationen an der Schleifenbedingung oder an `i++` laufen auf eine Exception, ein Timeout oder einen leeren Schleifendurchlauf hinaus. Daran scheitern die Tests mit gültigen Passwörtern.
  - **Ziffer und Großbuchstabe:** Umgedrehte Prüfungen fangen `rejectsWithoutDigit`, `rejectsWithoutUpperCase` und die Tests mit gültigen Passwörtern.
  - **Benutzername:** Mutationen an der `null`-Prüfung, an `isEmpty()` und an `contains` erkennen `acceptsWithEmptyUserName`, `rejectsWhenUserNameIsContainedIgnoringCase` und `acceptsWhenUserNameIsNotContained`.
  - **Rückgabewerte:** Ersetzte `true`/`false`-Rückgaben fallen ebenfalls durch die vorhandenen Fälle auf.

Falls der PIT-Bericht doch einen überlebenden Mutanten zeigt, schreibe ich in der nächsten Runde gezielt einen Test dafür.
