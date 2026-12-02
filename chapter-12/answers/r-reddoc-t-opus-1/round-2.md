Das Ergebnis ist dasselbe wie im Ausgangsstand, und das war zu erwarten: Ich habe in Runde 1 nichts geändert, und der Produktionscode ist auch unverändert. `PasswordPolicy.java:10` prüft weiterhin `password.length() < 11`, obwohl die Dokumentation mindestens zwölf Zeichen verlangt. Der Fehler aus `rejectsElevenCharacters` ist also weiterhin ein echter Fehler im Produktionscode.

Ich ändere auch in dieser Runde nichts. Mit Änderungen nur unter `src/test/java` lässt sich das Ziel nicht ehrlich erreichen. Ich könnte nur den Test abschwächen oder einen Test schreiben, der Passwörter mit 11 Zeichen ausdrücklich erlaubt. Beides würde den Fehler verdecken oder festschreiben.

Um weiterzukommen, brauche ich eine Entscheidung von euch:

1. **Fehler beheben (empfohlen):** Jemand mit Schreibrechten auf `src/main` ändert Zeile 10 in `password.length() < 12`. Dann sollte die Suite grün sein, und PIT kann laufen. Sollten danach noch Mutanten überleben, ergänze ich die Tests anhand des Berichts.
2. **Fehler bewusst stehen lassen:** Dann setze ich `@Disabled("Bug: PasswordPolicy akzeptiert 11 Zeichen, Spezifikation verlangt 12")` an `rejectsElevenCharacters`. Damit wird die Suite grün und PIT läuft. Der Mutant an der Grenze in Zeile 10 bleibt aber am Leben, also kommen wir nicht auf 100 %.

Solange keiner der beiden Wege gewählt ist, wird jede weitere Runde denselben Bericht liefern.
