Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 16 Tests angelegt. Ausgeführt habe ich nichts; ob alle Tests grün sind und wie viele Mutanten fallen, zeigt erst der Bericht der Pipeline.

**100 Prozent sind mit Tests allein vermutlich nicht erreichbar.** In Zeile 17 (`configuredMinimum > minimum`) erzeugt PIT voraussichtlich die Grenzmutante `>=`. Sie unterscheidet sich nur, wenn `configuredMinimum == 12` ist. Dann setzt der Code `minimum = 12`, und das ist genau der Wert, der ohnehin schon gilt. Das Verhalten ist also identisch, und kein Test kann diese Mutante töten. Ich rechne mit genau einer überlebenden Mutante. Der Test `configuredMinimumOfTwelveBehavesLikeDefault` prüft diesen Grenzfall trotzdem und belegt, dass beide Varianten dasselbe tun.

Wegzubekommen wäre diese Mutante nur außerhalb von `src/test/java`, und das darf ich nicht ändern. Zwei Möglichkeiten:
- Die Bedingung in `PasswordPolicy` umschreiben, z. B. `int minimum = Math.max(12, configuredMinimum);`.
- Die Mutante in der PIT-Konfiguration ausschließen.

Die Tests sind darauf ausgelegt, alle anderen Mutanten zu töten:
- **Mindestlänge:** genau 12 Zeichen gilt, 11 nicht. Ein konfigurierter Wert unter 12 senkt die Grenze nicht, mit 13 und 14 wird sie angehoben.
- **`null`-Passwort:** wird abgelehnt. Mutanten, die die `null`-Prüfung entfernen, laufen in eine NullPointerException und gelten damit als getötet.
- **Schleife:** Schleifen-Mutanten (`<=` oder `i--`) lösen einen Indexfehler aus.
- **Ziffer und Großbuchstabe:** einzeln fehlend, beide fehlend und an verschiedenen Positionen.
- **Benutzername:** `null`, leer, im Passwort enthalten (auch bei anderer Groß-/Kleinschreibung) und nicht enthalten.

Falls der Bericht außer der Mutante in Zeile 17 noch etwas zeigt, kümmere ich mich in der nächsten Runde darum.
