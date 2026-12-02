Ich habe den Fehler im Code behoben, die Tests aber nicht verändert. Ausführen konnte ich nichts, das Ergebnis ist also nur per Lesen abgeleitet.

**Änderung:** `PasswordPolicy.java:10` prüfte `password.length() < 11`. Die Klassen-Javadoc verlangt aber mindestens zwölf Zeichen, und `acceptsTwelveCharacters` passt dazu. Die Grenze lautet jetzt `< 12`. Damit sollte `rejectsElevenCharacters` grün werden, und PIT läuft wieder, weil die Suite dann durchläuft.

**Warum ich keine neuen Tests hinzugefügt habe:** Ich bin die Standard-Mutatoren von PIT (Negate Conditionals, Conditionals Boundary, Inline Constants, Increments, Return Values, Void Method Calls, Null Returns, Empty Returns, Math) einzeln gegen die Testfälle durchgegangen. Jede Mutation, die ich gefunden habe, bricht mindestens einen bestehenden Test. Dazu gehören Grenze 11/12/13, die Schleifenmutanten, `digit`/`upperCase` bei Initialwert und Zuweisung, die Kombination `!digit || !upperCase`, sowie der Benutzername-Zweig mit `null`, leer, ohne Groß-/Kleinschreibung und mit `contains`. Ob das in der Praxis stimmt, zeigt erst der PIT-Bericht.

**Risiken für die nächste Runde:**
- Die Pipeline meldete keinen XML-Bericht. Das lag vermutlich nur am roten Testlauf. Falls PIT trotz grüner Suite wieder keinen Bericht schreibt, liegt es womöglich an `pitest-junit5-plugin` 1.2.3 zusammen mit JUnit 6.1.3.
- Falls PIT Mutanten meldet, die überlebt haben, nenne ich dir die Zeilen aus dem Bericht und ergänze dann gezielt Tests.
