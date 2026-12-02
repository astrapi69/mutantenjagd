Die Pipeline meldet 16 von 17 Mutanten als getötet. Der einzige überlebende Mutant ist der, den ich vorher als äquivalent eingeschätzt habe, und er lässt sich mit Tests nicht töten. Ich habe deshalb keine weiteren Änderungen vorgenommen.

**Der überlebende Mutant:** In `PasswordPolicy.java:17` wird `configuredMinimum > minimum` zu `>=`. Der Unterschied tritt nur bei `configuredMinimum == 12` auf. Dann setzt das Original `minimum` auf 12, und der Mutant setzt es auf `configuredMinimum`, also ebenfalls 12. Beide liefern für jede Eingabe dasselbe Ergebnis. Kein Test kann zwischen beiden unterscheiden.

**Konsequenz:** 100 % getötete Mutanten sind mit den aktuellen Vorgaben nicht erreichbar, weil die Quelle nicht geändert werden darf. Die höchstmögliche Quote ist 16 von 16 töt­baren Mutanten, und die liegt bereits vor.

**Mögliche Wege, falls du die 100 % trotzdem willst:**
- Die Bedingung in `PasswordPolicy.java` so umschreiben, dass der Mutant nicht mehr entsteht (z. B. `minimum = Math.max(12, configuredMinimum)`). Das verändert `src/main`, was du ausgeschlossen hast.
- Die Klasse von PIT ausnehmen oder den Mutanten per `excludedMethods`/Konfiguration ausschließen. Das ändert aber den Messwert und nicht das Verhalten, und die `pom.xml` gehört ebenfalls nicht zu den Dateien, die ich ändern darf.

Ich empfehle, den Mutanten als äquivalent zu dokumentieren und die 16/17 so zu akzeptieren. Sag Bescheid, wenn du einen der beiden Wege willst.
