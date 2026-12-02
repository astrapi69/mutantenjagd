Ich habe die neue Testklasse `ShippingRateBoundaryTest` angelegt. Ausgeführt habe ich nichts, die Ergebnisse kommen aus der Pipeline. `ShippingRate` und `ShippingRateRulesTest` habe ich nicht verändert.

**Abweichung zwischen Beschreibung und Code**
- Die Beschreibung sagt: Standardversand ist ab 100 Euro Bestellwert gratis. Das heißt, bei 10.000 Cent ist er bereits kostenlos.
- Der Code prüft dagegen `orderValueInCents > 10_000` (`ShippingRate.java:23`). Bei genau 10.000 Cent kostet der Versand deshalb noch 399 statt 0.
- Das ist die Ursache für den roten Test `standardShippingIsFreeFromAnOrderValueOfOneHundredEuros`. Er bleibt rot, ich habe die Erwartung nicht angepasst.
- Die Korrektur wäre `>=` statt `>`. Ob Beschreibung oder Code stimmt, entscheidest du, deshalb habe ich den Code nicht geändert.

**Folgen für PIT**
- PIT bricht bei einer roten Suite ab, wie schon im Ausgangsbericht. Solange die Abweichung besteht, gibt es keinen Mutationsbericht und damit keine 100 Prozent.
- Auch nach einer Korrektur auf `>=` würde ich zuerst den Bericht abwarten. Mit dem heutigen `>` wäre die Mutation `>` zu `>=` der Grenzfall, den nur der rote Regeltest abfängt.

**Neue Tests**
- **Aus der Beschreibung, ohne Tag:**
  - 9.999 Cent Bestellwert sind nicht gratis.
  - 10.001 Cent sind gratis.
  - Express bei genau 10.000 Cent kostet 899 und ist nicht gratis.
- **Nur aus dem Code abgelesen, mit `@Tag("ist-verhalten")`:**
  - Gewicht 0 und -1 werden abgelehnt.
  - 1 g und 31.500 g werden akzeptiert, 31.501 g wird abgelehnt.
  - Die Preisstufen an den Grenzen: 1.001 g kostet 699, 5.000 g kostet 699, 5.001 g kostet 1.649.
  - Der Express-Aufschlag von 500 gilt auch in der mittleren und der schwersten Stufe.
  - Der Gratisversand gilt auch für schwere Pakete.

Die Beschreibung nennt nur die Stufe bis 1 kg (399 Cent) und den Express-Aufschlag. Preise und Grenzen der anderen Stufen sowie die Gewichtsprüfung stammen deshalb aus dem Code.
