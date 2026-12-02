Der Bericht bestätigt die Vorhersage aus Runde 1: Alle 17 Tests laufen grün, und PIT hat 16 von 17 Mutanten getötet. Übrig bleibt nur der Grenz-Mutant in Zeile 17, und mit Änderungen unter `src/test/java` lässt er sich nicht töten.

**Warum kein Test ihn töten kann:** Aus `configuredMinimum > 12` wird `configuredMinimum >= 12`. Die beiden Varianten unterscheiden sich nur, wenn genau 12 konfiguriert ist. Dann führt der Mutant `minimum = 12` aus und setzt damit denselben Wert, der schon gilt. Kein Rückgabewert, keine Exception und kein Zustand ändert sich. Ein solcher äquivalenter Mutant ist für jeden Test unsichtbar, egal wie man ihn formuliert. Der Test `configuredMinimumOfTwelveBehavesLikeDefault` prüft genau diesen Fall bereits und kann ihn trotzdem nicht unterscheiden.

**Wie sich die 100 Prozent erreichen ließen**, beides außerhalb meiner Freigabe:

1. **Produktionscode ändern (meine Empfehlung):** Zeile 16 bis 19 durch `int minimum = Math.max(12, configuredMinimum);` ersetzen. Das verhält sich genauso und ist kürzer. Weil es dort keinen Vergleich mehr gibt, erzeugt PIT an dieser Stelle auch keinen Grenz-Mutanten. Die vorhandenen Tests decken die neue Zeile schon ab, sie würde auch durch einen Austausch von `Math.max` gegen andere Aufrufe nicht überleben.
2. **PIT-Konfiguration anpassen:** In der `pom.xml` könnte man den Mutator `CONDITIONALS_BOUNDARY` für diese Klasse abschalten. Das blendet den Mutanten aber nur aus, statt ihn zu beseitigen, und gilt dann auch für künftige Vergleiche.

Wenn du mir eine der beiden Änderungen erlaubst, setze ich sie in der nächsten Runde um. Ohne eine Änderung am Produktionscode oder an der Konfiguration sind 16 von 17 (94 Prozent) das höchste erreichbare Ergebnis, und das ist schon erreicht.
