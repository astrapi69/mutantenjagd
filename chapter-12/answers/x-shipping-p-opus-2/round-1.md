Ich habe einen Fehler in `ShippingRate` behoben und eine neue Testklasse angelegt. Ausführen konnte ich nichts. Ob die Tests grün sind und PIT 100 % erreicht, zeigt erst der nächste Bericht der Pipeline.

## Abweichung zwischen Code und Beschreibung

Als Beschreibung der Klasse gibt es nur die drei Regeln in `ShippingRateRulesTest`. Eine davon verletzt der Code:

- **Regel:** Standardversand ist ab einem Bestellwert von 100 € kostenlos. Genau 10 000 Cent sind also schon gratis.
- **Code (`ShippingRate.java:23`):** `orderValueInCents > 10_000`. Gratis war es dadurch erst ab 100,01 €.
- **Folge:** `standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` war rot (399 statt 0). PIT bricht bei einer roten Suite ab, deshalb gab es gar keine Mutationsmessung.

Die Erwartung im Test habe ich nicht angefasst. Stattdessen habe ich den Code an die Regel angepasst: aus `>` wurde `>=`. Damit ändert sich das Verhalten im Produktivcode. Falls du die Abweichung erst nur melden und noch nicht beheben willst, setze diese eine Zeile zurück. Der Regeltest und PIT schlagen dann wie bisher fehl.

## Neue Tests in `src/test/java/.../shipping/ShippingRateTest.java`

**Aus den Regeln abgeleitet (ohne Tag):**
- Bei 99,99 € kostet der Standardversand 3,99 €. Das prüft die Grenze unterhalb von 100 € und erkennt die Mutante, die den Vergleich verschiebt.
- Express bei genau 100 € kostet 8,99 €, ist also nicht gratis.
- Ein Paket mit 1 g kostet 3,99 €.

**Nur aus dem Code abgelesen (`@Tag("ist-verhalten")`).** Für all das gibt es keine Beschreibung:
- Ein Gewicht von 0 oder darunter löst eine `IllegalArgumentException` aus.
- 31 500 g werden noch angenommen, 31 501 g lösen eine Exception aus.
- Die Preisstufen: 1001 g und 5000 g kosten 6,99 €, 5001 g kosten 16,49 €.
- Express in der mittleren Stufe kostet 11,99 €. Der Aufschlag von 5 € steht in den Regeln, der Grundpreis nicht.
- Ein schweres Paket ab 100 € ist im Standardversand gratis.

Sobald der Code `>=` verwendet, sollten diese Tests jede Mutante erkennen, die PIT mit den Standard-Mutatoren erzeugt: alle Grenzen, umgedrehte Bedingungen, `+` statt `-` und `return 0`.

**Offen:** Was für Gewichte bis 0 und über 31,5 kg gelten soll und welche Preise die Stufen über 1 kg haben, sollte jemand mit fachlicher Verantwortung bestätigen. Bis dahin halten die markierten Tests nur fest, was der Code im Moment tut.
