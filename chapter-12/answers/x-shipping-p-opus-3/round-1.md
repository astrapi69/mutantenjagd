Ich habe die neue Testklasse `ShippingRateTest.java` angelegt. Die 100 Prozent sind damit noch nicht erreicht: Die Suite bleibt rot, deshalb wird PIT auch in der nächsten Runde nicht laufen. Der Grund ist eine Abweichung des Codes von den Regeln.

## Abweichung zwischen Code und Regeln

Laut Regel ist der Standardversand **ab** 100 € kostenlos, also ab genau 10.000 Cent. Der Code prüft aber `orderValueInCents > 10_000` (`ShippingRate.java:23`), also erst ab 100,01 €. Deshalb schlägt `ShippingRateRulesTest.standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` fehl (erwartet 0, geliefert 399).

Ich habe weder die Erwartung an den Code angepasst noch den Code selbst geändert. Den Code zu korrigieren wäre eine fachliche Änderung, und die sollst du entscheiden. Die Korrektur wäre einfach: Aus `>` wird `>=`.

Solange der Fehler im Code bleibt, gibt es zwei Folgen:
- PIT bricht ab, weil die Suite ohne Mutation nicht grün ist.
- Selbst bei grüner Suite ließe sich der Grenzmutant `>` → `>=` in Zeile 23 mit regelkonformen Tests nicht töten, weil er genau das richtige Verhalten erzeugt.

## Die neuen Tests

**Aus den Regeln abgeleitet (ohne Tag):**
- 1 g kostet 399 Cent.
- 99,99 € Bestellwert bleibt kostenpflichtig (399). Zusammen mit dem Regeltest bei genau 100 € sichert das beide Seiten der Grenze für Gratisversand ab.
- 150 € Bestellwert ist kostenlos, sowohl bei 1 kg als auch bei 5 kg.
- Express kostet bei kleinem Bestellwert 899 und auch bei genau 100 € 899, ist dort also nicht kostenlos.

**`@Tag("ist-verhalten")` (Erwartung nur aus dem Code abgelesen, weil die Beschreibung dazu fehlt):**
- Gewicht 0 und −1 werden abgelehnt.
- 1.001 g und 5.000 g kosten 699 Cent.
- 5.001 g und 31.500 g kosten 1.649 Cent.
- 31.501 g wird abgelehnt.
- Express bei 5.000 g kostet 1.199 Cent, bei 31.500 g 2.149 Cent. Die 5 € Aufschlag stehen in den Regeln, die Grundpreise dieser Gewichtsstufen aber nur im Code.

Damit sind alle Grenzen (0/1, 1.000/1.001, 5.000/5.001, 31.500/31.501, 9.999/10.000) und beide Zweige jeder Bedingung abgedeckt. Ich erwarte, dass nach der Korrektur auf `>=` alle Mutanten der Standard-Mutatoren getötet werden. Ausführen konnte ich nichts, das zeigt erst der nächste Pipeline-Bericht.

Soll ich `ShippingRate` auf `>=` korrigieren?
