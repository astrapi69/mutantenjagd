Der Bericht bestätigt die Analyse: 16 von 17 Mutanten sind getötet, und der einzige überlebende ist der erwartete äquivalente Mutant in Zeile 17.

**Warum er mit Tests nicht zu töten ist:** `if (configuredMinimum > minimum) minimum = configuredMinimum;` ergibt bei `>=` exakt dasselbe Ergebnis, denn wenn beide Werte gleich sind, wird `minimum` durch denselben Wert ersetzt. Kein Eingabewert unterscheidet das Original von der Mutante, also kann auch kein Test sie fehlschlagen lassen. Ein Test, der nur die Mutation „zählt“, wäre ein Scheintest, den ich nicht schreiben will.

**Was 100 % erfordern würde** (beides liegt außerhalb von `src/test/java`):

1. **Quelltext ändern**, z. B. `int minimum = Math.max(12, configuredMinimum);`. Der bedingte Zweig entfällt, und der Mutant existiert nicht mehr. Die Semantik bleibt gleich.
2. **PIT konfigurieren**, z. B. mit `excludedMethods` oder einem Mutator-Ausschluss in der `pom.xml`. Das ist eine Entscheidung über die Messung selbst und sollte bewusst getroffen werden, nicht stillschweigend.

Ich habe nichts davon umgesetzt. Die Testdatei bleibt wie sie ist, weil es dort nichts mehr zu verbessern gibt.

Soll ich eine der beiden Varianten vorbereiten? Ich würde Variante 1 bevorzugen, weil sie den Code selbst vereinfacht. Ändern müsstest du dann selbst bzw. mir die Freigabe dafür geben, da die Quelldatei außerhalb meines Bereichs liegt.
