In dieser Runde habe ich nichts geändert. Der Bericht zeigt dasselbe Problem wie zuvor, und ich sehe keinen Weg, es innerhalb deiner Regeln zu beheben.

**Stand**
- 16 von 17 Tests sind grün, darunter alle neuen. Rot ist nur `ShippingRateRulesTest.standardShippingIsFreeFromAnOrderValueOfOneHundredEuros`.
- Der Test erwartet laut Beschreibung 0 Cent bei genau 100 Euro Bestellwert. Der Code liefert 399, weil er `orderValueInCents > 10_000` prüft (`ShippingRate.java:23`). Die Beschreibung verlangt `>= 10_000`.
- PIT bricht bei einer roten Suite ab und schreibt keinen Bericht. Damit gibt es weder Mutationswerte noch Kandidaten für überlebende Mutanten.

**Warum ich nichts weiter unternehme**
- Ich könnte den Test aus dem PIT-Lauf ausschließen, etwa mit `excludedTestClasses` im pom. Dann würde PIT laufen, aber der Test, der die Abweichung aufdeckt, wäre versteckt. Das halte ich für Schönfärberei, und die Regeltests sollen so bleiben, wie sie sind.
- Die Erwartung an den Code anzupassen ist durch Regel 1 ausgeschlossen.
- Den Code zu korrigieren ist technisch möglich, es wäre eine Ein-Zeichen-Änderung. Du hattest aber verlangt, die Abweichung zu melden. Ob die Beschreibung oder der Code stimmt, ist deine Entscheidung.

**Entscheidung für dich**
- **Variante A:** Ich ändere in `ShippingRate.java:23` `>` zu `>=`. Dann wird die Suite grün und PIT liefert einen Bericht. In der nächsten Runde würde ich die übrigen überlebenden Mutanten angehen.
- **Variante B:** Der Code gilt, und die Beschreibung ist falsch. Dann müsste jemand den Regeltest korrigieren. Das darf ich nicht, weil `ShippingRateRulesTest.java` tabu ist.
- **Variante C:** Alles bleibt wie jetzt. Dann liefert die Pipeline weiter keinen PIT-Bericht, und die 100 Prozent sind nicht erreichbar.

Ich empfehle Variante A. Sag mir, ob ich sie umsetzen soll.
