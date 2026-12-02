Ich habe nichts geändert, weil der Fehler in `PasswordPolicy` liegt und nicht in den Tests.

**Ursache:** In `PasswordPolicy.java:10` steht `password.length() < 11`. Laut Javadoc sind mindestens zwölf Zeichen verlangt, es müsste also `< 12` heißen. Deshalb schlägt `rejectsElevenCharacters` fehl. Der Test ist korrekt, denn er prüft genau die Vorgabe. PIT bricht ab, weil die Suite schon ohne Mutation rot ist. Darum gibt es auch keinen `mutations.xml`-Bericht.

**Warum ich die Tests nicht anpasse:** Ich darf nur unter `src/test/java` schreiben. Den Test auf das fehlerhafte Verhalten umzuschreiben, ihn zu löschen oder zu deaktivieren, würde den Fehler verstecken. Die Pipeline wäre dann grün, aber die Messung wertlos.

**Nötige Korrektur (von dir):**
```java
if (password == null || password.length() < 12) {
```

**Erwartung nach der Korrektur:** Ich habe die übrigen Zweige gegen die vorhandenen Tests durchgesehen und rechne mit 100 % getöteten Mutanten. Das ist nur eine Einschätzung, ausgeführt habe ich nichts.

- **Grenze bei 12 Zeichen:** `acceptsTwelveCharacters` und `rejectsElevenCharacters` fangen Mutationen an der Längengrenze ab.
- **Ziffer und Großbuchstabe:** `rejectsWithoutDigit` und `rejectsWithoutUpperCase` decken beide Prüfungen ab.
- **Benutzername:** `null`, leer, enthalten (mit Groß- und Kleinschreibung gemischt) und nicht enthalten sind alle getestet.

Wenn du die Korrektur eingespielt hast, schick mir den nächsten Pipeline-Bericht. Ich ergänze dann gezielt Tests für Mutanten, die überleben. Wenn ich `src/main` ausnahmsweise ändern darf, mache ich die Korrektur auch selbst.
