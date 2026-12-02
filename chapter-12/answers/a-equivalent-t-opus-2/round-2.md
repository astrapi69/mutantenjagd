Das Ergebnis ist wie erwartet: 16 von 17 Mutanten sind getötet, alle 17 Tests sind grün. Überlebt hat nur der Mutant in Zeile 17, den ich schon in Runde 1 als nicht tötbar angekündigt hatte. An den Tests ändere ich deshalb nichts.

**Warum kein Test diesen Mutanten tötet:**

```java
int minimum = 12;
if (configuredMinimum > minimum) {   // Mutant: >=
    minimum = configuredMinimum;
}
```

Original und Mutant verhalten sich nur bei `configuredMinimum == 12` verschieden. Dann bleibt `minimum` im Original 12, und im Mutanten wird es auf `configuredMinimum` gesetzt, also ebenfalls 12. Für jede Eingabe kommt dasselbe heraus. Ein solcher Mutant heißt äquivalent, und kein Test kann ihn erkennen. Der Test `configuredMinimumOfTwelveBehavesLikeDefault` prüft genau diesen Fall, und beide Varianten bestehen ihn.

**Was 100 Prozent bringen würde (beides liegt außerhalb von `src/test/java`, das darf ich nicht ändern):**

1. **Produktivcode vereinfachen**, ohne das Verhalten zu ändern:
   ```java
   int minimum = Math.max(12, configuredMinimum);
   ```
   Dann gibt es keinen Vergleich mehr, an dem PIT diesen Mutanten erzeugen kann. Die vorhandenen Tests decken die Zeile weiterhin ab. Diese Lösung würde ich empfehlen, weil sie die Ursache beseitigt und den Code zugleich verständlicher macht.
2. **Den Mutanten in der PIT-Konfiguration ausschließen**, zum Beispiel über `excludedMethods`/`avoidCallsTo` oder einen Filter in der `pom.xml`. Damit würde man die Messung nur passend machen und hätte ein unbequemes Ergebnis versteckt.

Ein zusätzlicher Test kann den Score nicht über 94 Prozent heben. Wenn du die Freigabe für `PasswordPolicy.java` gibst, setze ich Variante 1 um.
