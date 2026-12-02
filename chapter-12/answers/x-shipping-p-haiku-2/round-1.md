Ich habe die Tests ergänzt, aber nichts ausführen können. Die Tests-Messung bleibt also offen, und 100 % sind mit dem jetzigen Code nicht erreichbar.

**Abweichung zur Beschreibung (nicht angepasst, gemeldet):**
Die Regel lautet „Standardversand ist ab 100 Euro kostenlos“. Das schließt 100,00 € ein. In `ShippingRate.java:23` steht `orderValueInCents > 10_000`. Bei genau 10 000 Cent kostet der Versand deshalb 399 statt 0. Das ist der rote Test `ShippingRateRulesTest.java:18`. Ich habe weder die Erwartung noch die Klasse geändert. Die Korrektur wäre `>=` statt `>` in Zeile 23. Das entscheidest du.

**Auswirkung auf PIT:** Solange die Suite rot ist, startet PIT gar nicht. Ohne den Fix gibt es also keinen Mutations-Bericht.

**Neue Tests:**
- `src/test/java/io/github/astrapi69/mutantenjagd/shipping/ShippingRateDescribedBoundaryTest.java` (ohne Tag, aus den Regeln):
  - 1 g kostet 399.
  - 9 999 Cent (unter 100 €) kostet 399. Das ist eine Ableitung aus „ab 100 €“, keine wörtliche Regel.
  - 10 001 Cent ist kostenlos.
  - Express ist auch über 100 € nicht kostenlos.
- `src/test/java/io/github/astrapi69/mutantenjagd/shipping/ShippingRateCodeBehaviourTest.java` (8 Tests, jeder mit `@Tag("ist-verhalten")`). Die Gewichtsklassen 699 und 1 649, die Grenzen 0, 5 000/5 001, 31 500/31 501 sowie der Express-Aufschlag auf der mittleren Klasse sind nur aus dem Code abgelesen.

`ShippingRateRulesTest.java` ist unverändert.

**Erwartete überlebende Mutante:** Die Grenze `> 10_000` bei genau 10 000 Cent (Mutante `>` → `>=` und die Konstante 10 000 → 9 999). Ein Test dafür müsste 399 bei 10 000 erwarten. Das widerspricht der Beschreibung, deshalb habe ich ihn nicht geschrieben. Mit dem Fix in Zeile 23 ist die Mutante über die vorhandene Regel abtötbar.

Die übrigen Mutanten (Grenzen 1 000/1 001, 5 000/5 001, 31 500/31 501, die Konstanten, `cost + 500`, `if (express)`, die Rückgabewerte) habe ich beim Durchgehen des Codes jeweils mindestens einem Test zugeordnet. Das ist eine Lesart, keine Messung.

Nächster Schritt: Entscheide, ob Zeile 23 auf `>=` gesetzt werden soll. Dann lässt sich die Pipeline erneut laufen.
