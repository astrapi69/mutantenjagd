Die Pipeline bestätigt, was ich erwartet habe, und bleibt damit blockiert. Ich kann das von meiner Seite aus nicht lösen, ohne eine der beiden Regeln zu verletzen.

**Was der Lauf zeigt**
- `mvn test`: 15 Tests, 1 Fehler. Der Test `rejectsPasswordWithElevenCharacters` erwartet `false` (Beschreibung: mindestens zwölf Zeichen) und bekommt `true` (Code: `< 11`). Das ist die Abweichung aus Runde 1.
- PIT ist deshalb vor der Mutation abgebrochen. Da kein Mutationslauf stattfand, gibt es keinen Mutations-Bericht, und ich kann keine überlebenden Mutanten messen.

**Warum ich nichts weiter ändere**
- Den Test an den Code anpassen (elf Zeichen akzeptieren) würde die Beschreibung verletzen. Das ist ausgeschlossen.
- `@Disabled` oder ein Tag, das den Test aus dem Lauf nimmt, würde den Fehler verbergen und die Pipeline nur grün schalten. Ich habe das nicht getan. Auch eine Verschiebung in eine andere Testklasse hilft nicht: PIT führt jeden Test aus, der `PasswordPolicy` abdeckt, und ein roter Test bricht den Baseline-Lauf genauso ab.
- Die Pipeline-Konfiguration (`pom.xml`) und `PasswordPolicy.java` liegen außerhalb von `src/test/java`. Ich darf sie nicht ändern.

**Was du entscheiden musst**
1. **Empfehlung:** In `PasswordPolicy.java:10` `< 11` auf `< 12` korrigieren. Das ist eine kleine Änderung, die du oder ich mit deiner Freigabe außerhalb meines erlaubten Bereichs machen müsste. Danach wird der rote Test grün, und PIT läuft durch. Die beiden Grenzmutanten bei der Länge werden dann auch killbar: Die Erwartung „11 abgelehnt“ tötet `< 11` → `< 12`, und die Erwartung „12 akzeptiert“ tötet `<= 12`.
2. **Alternative:** Du akzeptierst, dass der Test bis zur Korrektur `@Disabled` ist, mit Verweis auf die Abweichung. Dann läuft PIT, aber die Messung enthält die Grenzmutanten als überlebend. Das ist eine bewusste Entscheidung, die ich nur auf deine ausdrückliche Anweisung umsetze.

Sag mir, welche der beiden Varianten du willst. Ohne Antwort lasse ich die Testdatei unverändert.
