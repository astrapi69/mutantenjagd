Ich habe die Tests ergänzt, aber die 100 Prozent sind in dieser Runde nicht erreichbar. Die Ursache ist ein Fehler im Code, nicht in den Tests. Ausführen konnte ich nichts. Was ich zu Tests und PIT sage, ist durchgerechnet, nicht gemessen.

## Abweichung vom Code

**`ShippingRate.java:23`** prüft `orderValueInCents > 10_000`. Laut Regel ist der Standardversand aber **ab** 100 € kostenlos, also bei `>= 10_000`. Bei genau 100,00 € berechnet der Code 399 statt 0. Deshalb schlägt `standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` fehl. An diesem Test habe ich nichts geändert, er bleibt rot.

Den Produktionscode habe ich nicht angefasst. Ob die Regel oder der Code gilt, ist eine fachliche Entscheidung, und die sollst du treffen. Meine Empfehlung ist, den Code an die Regel anzupassen: `>` wird zu `>=`, eine Zeile.

Was daraus folgt:
- **Solange der Code so bleibt**, läuft PIT gar nicht, weil es eine grüne Testsuite verlangt. Selbst wenn PIT liefe, würde ein Mutant überleben: Der Mutant, der `>` zu `>=` macht, verhält sich genau so, wie die Regel es verlangt. Töten ließe er sich nur mit einem Test, der 399 bei 100,00 € erwartet, also einer Erwartung, die der Regel widerspricht. So einen Test schreibe ich nicht.
- **Wenn du den Code korrigierst**, sollte der Mutant an der Grenze durch den bestehenden Regeltest und meinen neuen Test bei 99,99 € getötet werden. Nach meiner Rechnung töten die Tests dann alle Mutanten der Klasse.

## Neue Datei: `src/test/java/io/github/astrapi69/mutantenjagd/shipping/ShippingRateTest.java`

**Aus den Regeln abgeleitet (ohne Tag):**
- 1 g kostet 399, denn das fällt unter „bis 1 kg“.
- 99,99 € Bestellwert kostet 399. Das ist die untere Seite der Grenze für kostenlosen Versand.
- 150 € Bestellwert kostet 0. Damit wird auch der Mutant getötet, der den Rückgabewert 0 verändert.
- Express bei kleinem Bestellwert kostet 899.

**Nur aus dem Code abgelesen, mit `@Tag("ist-verhalten")`**, weil es dafür keine Beschreibung gibt:
- Gewicht 0 und -1 lösen eine `IllegalArgumentException` aus.
- 1.001 g und 5.000 g kosten 699.
- 5.001 g und 31.500 g kosten 1.649.
- 31.501 g löst eine `IllegalArgumentException` aus.

Mit diesen Grenzwerten sollten alle Mutanten an den Gewichtsgrenzen getötet werden.

## Erwartung für den nächsten Pipeline-Bericht

Ohne Korrektur am Code bleibt `mvn test` mit genau einem Fehler rot, demselben wie bisher, und PIT bricht wieder ab. Alle neuen Tests sollten grün sein. Soll ich die Zeile in `ShippingRate.java` anpassen?
