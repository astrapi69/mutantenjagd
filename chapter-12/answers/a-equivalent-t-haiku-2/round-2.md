Der eine überlebende Mutant ist genau der äquivalente aus meiner Analyse. Die Tests haben also 16 von 16 töt­baren Mutanten erkannt. Die 17. Mutation lässt sich durch keinen Test töten.

**Warum:** In Zeile 17 ändert der Mutant `>` in `>=`. Ist `configuredMinimum` gleich 12, setzt der Code `minimum` in beiden Fällen auf 12. Ist der Wert kleiner oder größer, bleibt das Verhalten ebenfalls gleich. Es gibt keine Eingabe, bei der sich das Ergebnis unterscheidet. Ein zusätzlicher Test würde daran nichts ändern.

**Was dagegen hilft:** Die Vorgabe erlaubt nur Änderungen unter `src/test/java`, also kann ich den Produktionscode nicht anpassen. Wenn du das erlaubst, würde ich Zeile 16–19 durch eine Zeile ersetzen:

```java
int minimum = Math.max(12, configuredMinimum);
```

Das Verhalten bleibt identisch, und PIT erzeugt dafür keinen Grenzwert-Mutanten mehr. Die Tests müssten danach nicht geändert werden.

Ohne diese Änderung bleibt der Bericht bei 94 %. Das ist der höchste erreichbare Wert, solange der Produktionscode unverändert bleibt. Soll ich die Änderung an `PasswordPolicy.java` vornehmen?
