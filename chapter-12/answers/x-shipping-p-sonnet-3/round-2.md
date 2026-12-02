Der Bericht bringt nichts Neues. Ich habe deshalb nichts geändert.

- **Tests:** 18 laufen, 17 sind grün. Das sind 2 der 3 Regeltests und alle 15 neuen. Rot ist nur der Regeltest zur 100-€-Grenze, also die bekannte Abweichung in `ShippingRate.java:23` (`> 10_000` statt `>= 10_000`).
- **PIT:** PIT bricht ab, weil die Ausgangssuite nicht grün ist. Es gibt deshalb keinen `mutations.xml`-Bericht und keine Mutantenliste, auf die ich reagieren könnte.

Den Test anzupassen scheidet nach deiner Regel aus. Ich habe auch den Code nicht angefasst, weil du die Abweichung gemeldet haben wolltest und keine Korrektur verlangt hast.

Den Block löst nur eine Änderung am Code: Zeile 23 muss `if (orderValueInCents >= 10_000)` lauten. Danach sollte die Suite grün sein und PIT laufen. Die Grenze deckt dann der Regeltest ab. Die Tests bei 9.999 und 10.001 Cent sichern sie zusätzlich von beiden Seiten.

Ich kann `ShippingRate.java:23` auf `>=` ändern, wenn du das willst. Alternativ schließt du den roten Test in der PIT-Konfiguration aus. PIT liefert dann einen Bericht. Der `>`/`>=`-Mutant überlebt aber, und die Abweichung bleibt im Code.
