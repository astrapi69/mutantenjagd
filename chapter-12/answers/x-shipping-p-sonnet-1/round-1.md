Ich habe `ShippingRateBehaviorTest.java` neu angelegt. `ShippingRate.java` und `ShippingRateRulesTest.java` habe ich nicht angefasst. Ich konnte nichts ausführen, die Tests sind also ungeprüft.

**Abweichung zwischen Beschreibung und Code**
- Die Regel lautet: Standardversand ist ab einem Bestellwert von 100 € gratis. Das heißt ab 10.000 Cent, einschließlich 10.000.
- `ShippingRate.java:23` prüft aber `orderValueInCents > 10_000`. Bei genau 10.000 Cent kostet der Versand deshalb 399 statt 0.
- `ShippingRateRulesTest.standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` bleibt rot. Das ist so gewollt. Die Korrektur im Code wäre `>=`. Ich habe sie nicht gemacht, weil du nur die Meldung verlangt hast.
- PIT bricht bei einer roten Suite ab. Bis der Code korrigiert ist, liefert die Pipeline also keinen PIT-Bericht.
- Nach der Korrektur auf `>=` ist der Mutant `>` bei 10.000 Cent durch den Regeltest abgedeckt.
- Solange der Code `>` hat, kann kein Test, der sich an der Beschreibung orientiert, den Mutanten `>=` töten. Dafür müsste er bei 10.000 Cent 399 erwarten, und das widerspricht der Beschreibung.

**Neue Tests**
- **Aus der Beschreibung, ohne Tag:**
  - 1 g kostet 399.
  - Bei 9.999 Cent Bestellwert ist der Versand nicht gratis.
  - Bei 10.001 Cent ist er gratis.
  - Express kostet bei kleinem Bestellwert 899.
- **Nur aus dem Code abgelesen, mit `@Tag("ist-verhalten")`:**
  - Gewicht 0 und -1 lösen eine Exception aus.
  - 31.500 g werden angenommen (1.649), 31.501 g lösen eine Exception aus.
  - Die Tarifgrenzen: 1.001 g und 5.000 g kosten 699, 5.001 g kostet 1.649.
  - Express in den mittleren und schweren Tarifen kostet 1.199 und 2.149.

Die Beschreibung nennt nur den Tarif bis 1 kg, die Gratisgrenze und den Express-Aufschlag. Die anderen Tarife und Gewichtsgrenzen stehen nur im Code.
