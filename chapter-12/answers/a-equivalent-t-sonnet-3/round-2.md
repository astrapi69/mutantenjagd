Der überlebende Mutant ist der, den ich schon vermutet hatte. Er lässt sich mit Tests nicht töten.

**Mutant:** Zeile 17, `configuredMinimum > minimum` wird zu `>=`.

**Warum er äquivalent ist:** Die beiden Bedingungen unterscheiden sich nur bei `configuredMinimum == 12`. Dann setzt die `>=`-Variante `minimum = 12`, und `minimum` ist schon 12. Das Verhalten von `accepts` bleibt in jedem Fall gleich. Weil das Programm nach außen identisch bleibt, kann kein Test ihn erkennen. Das habe ich in Runde 1 bereits mit dem Test `configuredMinimumTwelveBehavesLikeDefault` geprüft, und er überlebt trotzdem.

**Stand:** 16 von 17 Mutanten sind getötet (94 %). Mehr ist mit Tests allein nicht erreichbar. Ich habe keine Scheintests ergänzt, die nur Abdeckung vortäuschen würden.

Für die 100 Prozent gibt es zwei Wege, beide liegen außerhalb dessen, was ich ändern darf:
1. **Code vereinfachen:** In `PasswordPolicy` ersetzt man die Zeilen 16–19 durch `int minimum = Math.max(12, configuredMinimum);`. Dann gibt es an dieser Stelle keinen Grenzwert-Mutanten mehr. `Math.max` wird von PIT in der Standardkonfiguration nicht mutiert. Falls der Mutator `INLINE_CONSTS` oder ähnliche aktiv ist, prüfe ich das nach dem nächsten Bericht.
2. **Mutanten ausschließen:** Man schließt diesen Mutator oder diese Zeile in der PIT-Konfiguration aus, oder man wertet ihn als äquivalent.

Wenn du mir erlaubst, `PasswordPolicy.java` zu ändern, mache ich Weg 1. Die vorhandenen Tests passen unverändert dazu.
