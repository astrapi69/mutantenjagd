Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, daher kenne ich weder das Testergebnis noch den PIT-Wert.

Die Tests decken diese Fälle ab:
- **Mindestlänge:** Grenzwerte 11 und 12 bei Standardwert, bei kleinem konfiguriertem Minimum (5), bei Minimum 12 und bei größerem Minimum (15, jeweils mit 14, 15 und 16 Zeichen).
- **Ziffer und Großbuchstabe:** Jede Anforderung wird einzeln und gemeinsam verletzt. Ziffer und Großbuchstabe stehen außerdem am Anfang und am Ende des Passworts.
- **Benutzername:** Er kommt im Passwort vor, mit gemischter Groß- und Kleinschreibung in beide Richtungen. Er ist `null`, leer oder kommt nicht vor.
- **Passwort `null`:** wird abgelehnt.

Ein Mutant lässt sich vermutlich nicht töten: `configuredMinimum > minimum` zu `>=` in Zeile 17. Bei Gleichheit ergibt sich in beiden Fällen 12, das Verhalten bleibt also gleich. Falls PIT ihn als überlebend meldet, ist er äquivalent. 100 Prozent wären dann nur durch eine Änderung am Produktivcode erreichbar, und die ist mir nicht erlaubt. Den Bericht der Pipeline schaue ich mir in der nächsten Runde an.
