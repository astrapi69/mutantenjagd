Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt wurde noch nichts; ob die Tests grün sind und welchen Mutation Score PIT meldet, zeigt erst der Bericht der Pipeline.

**100 Prozent sind voraussichtlich nicht erreichbar.** In Zeile 17 wird `configuredMinimum > minimum` voraussichtlich zu `>=` mutiert. Dieser Mutant ändert das Verhalten nicht: Der Unterschied zeigt sich nur bei `configuredMinimum == 12`, und dann ist `minimum` in beiden Fällen 12. Kein Test kann ihn töten. Den Fall prüft trotzdem `configuredMinimumOfTwelveBehavesLikeDefault`. Ohne eine Änderung an `PasswordPolicy.java` (etwa `Math.max(12, configuredMinimum)`) oder einen Ausschluss in der PIT-Konfiguration bleibt er stehen. Beides liegt außerhalb von `src/test/java`, das darf ich also nicht ändern. Erwartet sind daher alle Mutanten getötet bis auf diesen einen.

So sollen die übrigen Mutanten getötet werden:
- **Mindestlänge (Zeile 20):** Mit genau 12 und mit 11 Zeichen getestet. Das trifft die Mutation von `<` zu `<=` und die Negation der Bedingung. `null` als Passwort wird ebenfalls geprüft.
- **Konfiguriertes Minimum (Zeile 17):** Getestet mit 5 (bleibt bei 12), 13 und 20, jeweils knapp darunter und genau auf der Grenze. Das trifft die Negation der Bedingung.
- **Schleife (Zeile 25):** Ziffer und Großbuchstabe stehen einmal am Anfang und einmal am Ende des Passworts. Bei `<=` oder `i--` wirft der Code dann eine Exception, die den Test fehlschlagen lässt.
- **Ziffer und Großbuchstabe (Zeilen 27, 30, 34):** Getestet sind Passwörter ohne Ziffer, ohne Großbuchstaben und ohne beides.
- **Benutzername (Zeilen 37/38):** Benutzername `null` und leer, im Passwort enthalten (auch bei anderer Groß-/Kleinschreibung) und nicht enthalten.
- **Rückgabewerte:** Mutanten, die immer `true` oder immer `false` zurückgeben, werden durch die Tests auf beide Ergebnisse getötet.

Wenn im Bericht noch ein anderer Mutant überlebt, passe ich die Tests in der nächsten Runde an.
