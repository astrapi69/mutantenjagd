Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich sie nicht. Ob alle Mutanten sterben, zeigt erst der PIT-Bericht aus der Pipeline.

Ich bin die Mutanten durchgegangen, die PIT mit den Standard-Mutatoren erzeugt, und habe für jeden einen Test vorgesehen, der ihn tötet:

- **Länge `< 11`:** Ein Passwort mit genau 10 Zeichen wird abgelehnt, eines mit genau 11 akzeptiert. Damit sterben die Mutanten, die die Grenze verschieben (`<=`) oder die Bedingung umkehren.
- **`password == null`:** Ein `null`-Passwort muss abgelehnt werden. Würde die Bedingung umgekehrt, würden auch gültige Passwörter abgelehnt, und das prüfen die anderen Tests.
- **Schleife (`i <= length`, `i--`):** Beide Mutationen werfen eine `StringIndexOutOfBoundsException`, und daran scheitert jeder Test, der ein Passwort mit ausreichender Länge prüft.
- **`isDigit` / `isUpperCase` umgekehrt:** Passwörter ohne Ziffer bzw. ohne Großbuchstaben müssen abgelehnt werden. Mit umgekehrter Prüfung würden sie durchgehen, weil sie andere Zeichen enthalten.
- **`!digit || !upperCase`:** Die einzelnen Teilbedingungen sind jeweils mit einem eigenen Fall abgedeckt: nur die Ziffer fehlt, nur der Großbuchstabe fehlt, beides fehlt.
- **Benutzername:** Getestet sind `null`, ein leerer String (ohne die `isEmpty`-Prüfung würde `contains("")` das Passwort ablehnen), ein enthaltener Name in verschiedener Groß- und Kleinschreibung und ein nicht enthaltener Name.
- **Rückgabewerte:** Es gibt Tests, die `true` erwarten, und Tests, die `false` erwarten. Damit sterben auch die Mutanten, die immer `true` oder immer `false` zurückgeben.

Falls im Bericht trotzdem ein Mutant überlebt, ergänze ich gezielt einen Test.
