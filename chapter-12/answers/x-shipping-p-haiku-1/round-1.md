Ich habe `ShippingRateBoundaryTest.java` angelegt. `ShippingRateRulesTest.java` und `ShippingRate.java` sind unverändert. Ich konnte nichts ausführen. Die Pipeline wird zeigen, ob die Tests grün sind und wie viele Mutanten fallen.

**Abweichung zwischen Code und Beschreibung**

- Regel 2 sagt: Standardversand ist ab 100 € (10 000 Cent) kostenlos. Der Code prüft `orderValueInCents > 10_000`, also ist genau 100 € noch nicht kostenlos. Der Code gibt für 10 000 Cent 399 zurück, die Beschreibung verlangt 0.
- Ich habe die Erwartung in `ShippingRateRulesTest` nicht angepasst. Der Test `standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` bleibt rot, genau wie in Ihrer Regel vorgesehen.
- Ein Test, der bei 10 000 Cent 399 erwartet, wäre nur aus dem Code abgelesen und widerspräche der Beschreibung. Deshalb habe ich keinen geschrieben.
- Folge: Die Suite bleibt rot, PIT startet nicht, und der Mutant `> 10_000` → `>= 10_000` bleibt ohne grüne Tests unentdeckt. Das Ziel von 100 % lässt sich in dieser Konstellation nicht erreichen. Die Korrektur wäre `>=` in `ShippingRate.java:23`. Das habe ich nicht gemacht, weil Sie nur die Abweichung melden sollten. Sagen Sie Bescheid, wenn ich den Code anpassen soll.

**Neue Tests**

Ohne Tag (Erwartung aus der Beschreibung):
- `aParcelOfOneGramCostsThreeEurosNinetyNine`: bis 1 kg kostet 399.
- `standardShippingIsFreeAboveOneHundredEuros`: über 100 € ist der Versand kostenlos (20 000 → 0).
- `standardShippingIsChargedBelowOneHundredEuros`: unter 100 € wird berechnet (9 999 → 399).
- `expressIsNeverFreeEvenAboveOneHundredEuros`: Express bleibt bei 20 000 € bei 899.

Mit `@Tag("ist-verhalten")` (Erwartung nur aus dem Code, weil die Beschreibung fehlt):
- Gewichtsgrenzen: 0 g und −1 g werfen `IllegalArgumentException`; 31 500 g wird akzeptiert, 31 501 g wird abgelehnt.
- Gewichtsstufen: 1 001 g → 699, 5 000 g → 699, 5 001 g → 1 649.
- Express: 3 000 g express → 1 199. Der Aufschlag von 5 € gilt laut Beschreibung, die Stufe 699 nur laut Code.

**Erwartete Mutanten-Abdeckung**

Die Grenzen bei 0, 1 000, 5 000 und 31 500 Gramm sowie der Express-Zweig und die Rückgabewerte sind abgedeckt. Der einzige Mutant, den grüne Tests nicht töten können, ist die Grenze bei 10 000 Cent.
