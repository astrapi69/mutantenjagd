Die Pipeline hat in Runde 1 genau dieselbe Abweichung gemeldet wie zuvor. Sonst ist alles grün: 15 Tests laufen, 14 bestehen, und die zwölf neuen Tests sind alle grün.

Der Blocker ist `ShippingRate.java:23`: `orderValueInCents > 10_000` sollte laut Beschreibung `>=` sein. Solange das so bleibt, kann PIT nicht starten, und es gibt keinen Mutationsbericht. Ich habe deshalb keine weiteren Änderungen vorgenommen. Die Regeln verbieten, die Regel-Erwartung oder den Produktionscode nach eigenem Ermessen anzupassen, und die Abweichung ist gemeldet.

Es gibt zwei Wege:

1. **Code korrigieren** (`>` zu `>=`). Das ist die Änderung, die Regel 2 verlangt. Die Regel-Testdatei bleibt unberührt und wird grün. PIT läuft an. Der Mutant `> 10_000` → `>= 10_000` ist dann durch die Regel-Tests erledigt, und die Pipeline kann die restliche Abdeckung messen. Ich kann das auf Ihr Go hin sofort machen.
2. **Code unverändert lassen.** Dann bleibt die Suite rot, und PIT kann nicht messen. Die Abweichung bleibt als offener Befund bestehen.

Welchen Weg sollen wir gehen?
