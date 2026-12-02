Die Pipeline zeigt denselben Stand wie in Runde 1. Die Suite läuft mit 11 Tests, davon ist `rejectsElevenCharacters` rot, und PIT startet deshalb nicht. Ich habe in dieser Runde nichts geändert, weil alle Wege zum grünen Lauf eine Entscheidung von dir brauchen.

Die Ursache liegt im Produktionscode: `PasswordPolicy.java:10` prüft `password.length() < 11`, die Spezifikation (Javadoc und `acceptsTwelveCharacters`) verlangt aber 12. Die Mutanten an dieser Grenze lassen sich nur mit einem Test töten, der 11 Zeichen akzeptiert. Das würde den Fehler festschreiben, deshalb tue ich es nicht.

Die Optionen:

1. **Empfehlung:** Die Zeile auf `password.length() < 12` ändern. Das liegt außerhalb von `src/test/java`, also brauche ich deine Erlaubnis. Danach sollte die Suite grün sein und PIT laufen können. Ich habe das nicht ausgeführt, nach meiner Analyse der vorhandenen Grenztests sollten aber die Grenzmutanten getötet werden.
2. `rejectsElevenCharacters` mit `@Disabled("Produktionsfehler: Mindestlänge ist 11 statt 12")` markieren. Dann wird die Suite grün, PIT läuft, aber der Fehler bleibt unbehoben und die 100 % werden für die Grenzmutanten nicht erreicht.

Welche Option soll ich umsetzen?
