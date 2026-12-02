Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 12 Tests angelegt. Ausgeführt habe ich nichts. Ob wirklich alle Mutanten getötet werden, zeigt erst der PIT-Bericht aus der Pipeline. Die Begründungen unten habe ich aus dem Code abgeleitet.

Ich bin von den Standard-Mutatoren von PIT ausgegangen. Für jede Bedingung in `PasswordPolicy` gibt es einen Test, der die mutierte Version scheitern lässt:

- **Längengrenze `< 11`:** Ein Passwort mit 10 Zeichen muss abgelehnt, eines mit genau 11 Zeichen angenommen werden. Das erwischt die Mutante, die `<` zu `<=` ändert.
- **`password == null`:** Ein `null`-Passwort muss abgelehnt werden. Fällt die Prüfung weg, wirft der Code eine `NullPointerException` und der Test schlägt fehl.
- **Schleife:** Ziffer und Großbuchstabe stehen in einem Test jeweils ganz am Ende des Passworts. Die Schleife muss also bis zum letzten Zeichen laufen. Läuft sie gar nicht, wird das Passwort fälschlich abgelehnt. Läuft sie mit `<=` ein Zeichen zu weit, gibt es eine Exception.
- **`isDigit` und `isUpperCase`:** Es gibt Fälle ohne Ziffer, ohne Großbuchstaben und ohne beides. Kehrt eine Mutante eine dieser Prüfungen um, wird ein solches Passwort fälschlich angenommen.
- **`userName == null` und `isEmpty()`:**
  - Bei `null` als Nutzername muss das Passwort angenommen werden. Fällt die `null`-Prüfung weg, wirft der Code eine Exception.
  - Bei einem leeren Nutzernamen muss es ebenfalls angenommen werden. Ohne die `isEmpty()`-Prüfung würde es abgelehnt, weil jeder Text den leeren Text enthält.
- **Nutzername im Passwort:** Der Nutzername ist einmal nicht enthalten und dreimal enthalten: in gleicher Schreibweise, in Großbuchstaben im Passwort und in Großbuchstaben im Nutzernamen. Die beiden letzten Fälle stellen sicher, dass beide Seiten vor dem Vergleich in Kleinbuchstaben umgewandelt werden.
- **Rückgabewerte:** Es gibt Tests, die `true` erwarten, und Tests, die `false` erwarten. Mutanten, die immer denselben Wert zurückgeben, fallen dadurch auf.

Die `pom.xml` habe ich nicht geändert. PIT leitet die zu prüfenden Klassen aus der groupId `io.github.astrapi69` ab, und das passt zum Paket der Klasse. Falls der Bericht überlebende Mutanten zeigt, ergänze ich in der nächsten Runde gezielt Tests.
