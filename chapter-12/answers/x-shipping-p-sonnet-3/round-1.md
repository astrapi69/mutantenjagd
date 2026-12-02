Ich habe die neue Testklasse `ShippingRateBehaviourTest.java` angelegt. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob alle Mutanten getötet werden, zeigt erst der nächste Pipeline-Bericht.

**Abweichung zwischen Beschreibung und Code**
- Die Regel lautet: Standardversand ist ab 100 € Bestellwert gratis. Das sind 10.000 Cent einschließlich.
- `ShippingRate.java:23` prüft `orderValueInCents > 10_000`, also erst ab 10.001 Cent. Genau bei 10.000 Cent kostet der Versand deshalb 399 statt 0.
- Dieser Fehler lässt `ShippingRateRulesTest.standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` rot werden (Zeile 18: erwartet 0, tatsächlich 399).
- Ich habe weder den Test noch den Code angepasst. Der Test bleibt rot, bis jemand die Bedingung auf `>=` ändert.
- Solange er rot ist, bricht PIT ab, weil es eine grüne Suite verlangt. Dann gibt es auch keine Mutationsquote.
- Die Entscheidung über die Änderung am Code überlasse ich dir.

**Tests aus der Beschreibung (ohne Tag)**
- 9.999 Cent Bestellwert sind nicht gratis.
- 10.001 Cent Bestellwert sind gratis.
- Express kostet 899, auch bei `Integer.MAX_VALUE` als Bestellwert.
- Express kostet bei Bestellwert 0 ebenfalls 899.

**Tests nur aus dem Code (`@Tag("ist-verhalten")`)**
Für diese Fälle gibt es keine Beschreibung:
- Gewicht 0 und -1 werden abgelehnt, 1 g wird akzeptiert.
- Die Preisstufen und ihre Grenzen: 1.001 g kostet 699, 5.000 g kostet 699, 5.001 g kostet 1.649.
- Das Höchstgewicht: 31.500 g wird akzeptiert, 31.501 g wird abgelehnt.
- Express auf der mittleren und der schwersten Stufe: 1.199 und 2.149.
- Gratisversand gilt auch für schwere Pakete.

Die Grenze 10.000 Cent selbst deckt der vorhandene Regeltest ab. Er tötet den `>`/`>=`-Mutanten, sobald der Code korrigiert ist.
