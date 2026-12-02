Der eine überlebende Mutant ist der, den ich vorhergesagt hatte: Zeile 17, `configuredMinimum > minimum` wird zu `>=`. Er ist äquivalent, also kann ihn kein Test töten.

- **Original:** Bei `configuredMinimum == 12` bleibt `minimum` 12.
- **Mutant:** Bei `configuredMinimum == 12` wird `minimum = configuredMinimum`, also ebenfalls 12.
- **Ergebnis:** In allen anderen Fällen verhalten sich beide Varianten gleich. Das Verhalten nach außen ist identisch, und mein Test mit Minimum 12 deckt genau diesen Grenzfall schon ab.

Alle 16 tötbaren Mutanten sind erkannt. Mehr als 16 von 17 ist mit Tests allein nicht erreichbar. Um das zu erzwingen, müsste ich Tests so verbiegen, dass sie die Implementierung statt des Verhaltens prüfen, etwa mit Reflection oder Bytecode-Tricks. Das würde nichts Sinnvolles absichern, deshalb habe ich es nicht gemacht.

Es gibt zwei saubere Wege zu 100 Prozent, beide außerhalb meiner Berechtigung (nur `src/test/java`):
1. **Produktivcode vereinfachen:** `int minimum = Math.max(12, configuredMinimum);` ersetzt die Bedingung. PIT erzeugt dafür keinen überlebenden Grenzmutanten mehr.
2. **Mutant ausschließen:** Den Mutator `CONDITIONALS_BOUNDARY` für diese Zeile in der PIT-Konfiguration ausnehmen oder den Mutanten als äquivalent dokumentieren.

Sag Bescheid, wenn ich die Testklasse noch ändern soll.
