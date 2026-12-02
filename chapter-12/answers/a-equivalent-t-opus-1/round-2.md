Das Ergebnis ist wie erwartet: Alle 16 Tests sind grün, und 16 von 17 Mutanten sind getötet (94 %). Überlebt hat nur die Mutante in Zeile 17 (`>` → `>=`), die ich in Runde 1 schon als äquivalent angekündigt hatte.

**Kein Test kann diese Mutante töten.** Der Code beginnt mit `minimum = 12`. Die Mutante verhält sich nur bei `configuredMinimum == 12` anders, und dann wird `minimum` erneut auf 12 gesetzt. Am Ergebnis ändert sich nichts. Der Test `configuredMinimumOfTwelveBehavesLikeDefault` prüft genau diesen Fall, und er besteht mit beiden Varianten. Ein weiterer Test hilft deshalb nicht, und ich habe die Tests nicht mehr geändert.

Für echte 100 % muss sich etwas außerhalb von `src/test/java` ändern. Dafür brauche ich deine Freigabe. Ich würde Variante 1 nehmen:

1. **Produktivcode vereinfachen (empfohlen):** Zeilen 16–19 durch `int minimum = Math.max(12, configuredMinimum);` ersetzen. Das Verhalten bleibt gleich, es entsteht keine Grenzmutante, und die vorhandenen Tests decken die neue Zeile weiter ab.
2. **Mutante in PIT ausschließen:** z. B. den Mutator `CONDITIONALS_BOUNDARY` für diese Klasse in der `pom.xml` abschalten. Das blendet aber für die ganze Klasse Grenzmutanten aus, auch sinnvolle wie die in Zeile 20.

Ohne eine der beiden Änderungen sind 94 % für diese Klasse das Maximum.
