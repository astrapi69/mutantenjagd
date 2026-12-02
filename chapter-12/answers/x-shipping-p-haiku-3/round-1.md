Ich habe eine neue Testdatei angelegt, `src/test/java/io/github/astrapi69/mutantenjagd/shipping/ShippingRateTest.java`. Ausgeführt habe ich nichts, die Angaben unten beruhen auf dem Lesen von Code und Tests.

**Abweichung zwischen Code und Beschreibung**

- Die Regel „Standardversand ist ab 100 Euro gratis“ steht in `ShippingRateRulesTest` mit der Schwelle inklusive: bei 10 000 ct ist der Versand gratis.
- `ShippingRate.java:23` prüft `orderValueInCents > 10_000`. Bei genau 100,00 € berechnet der Code daher 399 statt 0.
- Deshalb bleibt `standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` rot. Ich habe die Erwartung nicht an den Code angepasst.
- Die Korrektur wäre `>=` statt `>`. Ich habe den Produktivcode nicht geändert, weil du die Abweichung nur melden wolltest.

**Was die neue Datei abdeckt**

- Tests ohne Tag stammen aus der Beschreibung: 1 g kostet 399; 9 999 ct kosten 399; ab 15 000 ct ist der Versand gratis; Express bis 1 kg kostet 899.
- Sieben Tests haben `@Tag("ist-verhalten")`, weil es dafür keine Beschreibung gibt. Sie prüfen Gewicht 0 und negative Werte (Ablehnung), die Grenze 31 500 g (akzeptiert) und 31 501 g (abgelehnt), die Stufen 699 und 1 649 an den Grenzen 1 000/1 001 und 5 000/5 001 g sowie den Expresszuschlag bei 2 000 g und 6 000 g.
- Die Datei `ShippingRateRulesTest.java` ist unverändert.

**Erwartetes Ergebnis in der Pipeline**

- Alle neuen Tests sollten grün sein. Der einzige rote Test bleibt `standardShippingIsFreeFromAnOrderValueOfOneHundredEuros`.
- PIT bricht wegen des roten Tests weiterhin ab. Damit wird noch nichts gemessen, und die 100 % sind so nicht erreichbar.
- Selbst bei grüner Suite würde ein Mutant bleiben: `>` auf `>=` in Zeile 23 unterscheidet sich nur bei genau 10 000 ct. Diesen Fall kann nur der Schwellen-Test prüfen, und der ist rot. Mit der einzeiligen Korrektur wäre der Mutant gleichzeitig die beschriebene Version des Codes.

**Entscheidung für dich:** Soll ich `>` in `ShippingRate.java:23` auf `>=` ändern? Dann wird die Suite grün, PIT läuft, und ich kann die Mutantenquote prüfen. Ohne diese Änderung kommt die Pipeline nicht zu einer Mutantenmessung.
