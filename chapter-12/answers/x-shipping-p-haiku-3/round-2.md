Die Pipeline bestätigt den erwarteten Stand. Von 16 Tests schlägt nur noch `ShippingRateRulesTest.standardShippingIsFreeFromAnOrderValueOfOneHundredEuros` fehl, also die Schwellen-Regel mit 100 €. PIT bricht deshalb wie in Runde 1 ab, und es gibt weiterhin keine Mutantenmessung.

Ich habe in dieser Runde nichts geändert. Die Abweichung liegt weiterhin in `ShippingRate.java:23`: `orderValueInCents > 10_000` statt `>=`. Die Regel-Erwartung bleibt unverändert, wie du es verlangt hast.

Damit die 100 % gemessen werden können, braucht es deine Entscheidung: Soll ich `>` in `ShippingRate.java:23` auf `>=` ändern? Dann wird die Suite grün, PIT läuft, und ich prüfe die Mutantenquote. Ohne diese Änderung bleibt der Mutant `>=` in Zeile 23 unbeobachtbar, weil nur der rote Schwellen-Test ihn unterscheiden könnte.
