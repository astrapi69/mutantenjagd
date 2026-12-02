Der eine überlebende Mutant lässt sich mit Tests nicht töten. Mehr als 16 von 17 (94 %) sind mit Änderungen nur unter `src/test/java` nicht erreichbar.

Es ist der Mutant in Zeile 17, der `configuredMinimum > minimum` zu `>=` ändert. Er unterscheidet sich im Verhalten nur, wenn `configuredMinimum == 12` ist. Dann wird `minimum` im Original gar nicht neu gesetzt, im Mutanten wird es auf 12 gesetzt, und es hat danach denselben Wert 12. Für jede Eingabe liefert `accepts` also dasselbe Ergebnis. Ein Test kann den Unterschied nicht beobachten. Die 12-Fälle sind in `equalConfiguredMinimum` schon geprüft und haben nichts geändert.

Es gibt zwei Wege, die aber außerhalb meiner Vorgaben liegen:
- **Code ändern:** In `src/main` die Bedingung entfernen und `int minimum = Math.max(12, configuredMinimum);` schreiben. Dann gibt es diesen Mutanten nicht mehr. Die Math-Variante erzeugt eigene Mutanten, die die Tests aber töten sollten, weil sie Fälle unter, auf und über 12 prüfen.
- **Mutator ausschließen:** In der PIT-Konfiguration im `pom.xml` den Mutator `CONDITIONALS_BOUNDARY` für diese Methode ausschließen, oder den Mutanten dort als bekannt äquivalent markieren.

Ich habe nichts davon gemacht, weil ich nur Dateien unter `src/test/java` ändern darf. Sag mir, wenn ich den Code in `src/main` anpassen soll. Andernfalls bleibt es bei 16 von 17.
