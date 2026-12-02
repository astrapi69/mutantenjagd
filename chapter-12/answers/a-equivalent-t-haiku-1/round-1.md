Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Sonst wurde nichts geändert. Ich konnte die Tests und PIT nicht ausführen, die Mutanten sind also nur durch Lesen des Codes abgeleitet.

**Was die Tests abdecken**

- **Mindestlänge ohne Konfiguration (12):** 11 Zeichen wird abgelehnt, 12 und 13 werden akzeptiert. Das tötet die Vergleichs- und Grenzmutanten an `password.length() < minimum`.
- **Konfigurierte Mindestlänge:** `PasswordPolicy(5)` ändert die Untergrenze nicht. `PasswordPolicy(20)` lehnt 19 Zeichen ab und akzeptiert 20 und 25. Das tötet die negierte Bedingung `configuredMinimum > minimum`.
- **`null`-Passwort:** wird abgelehnt, ohne NPE.
- **Ziffer und Großbuchstabe:** fehlt eines oder beides, wird abgelehnt. Die Tests prüfen auch Positionen am Anfang, in der Mitte und am Ende, damit Mutanten in der Schleife (`i++` → `i += 2`, `<` → `<=`) auffallen. Außerdem gibt es einen Fall mit Nicht-ASCII-Großbuchstaben.
- **Benutzername:** `null` und leer werden akzeptiert. Ein enthaltener Name wird abgelehnt, auch bei abweichender Groß-/Kleinschreibung in Name oder Passwort. Das tötet die Mutanten an `toLowerCase()` und `contains()`.

**Erwartung für PIT:** Alle Mutanten außer einem sollten getötet werden.

**Nicht tötbar:** Die Bedingung `configuredMinimum > minimum` (Zeile 17) wird durch `>=` in einen äquivalenten Mutanten verwandelt. Bei `configuredMinimum == 12` setzt er `minimum = 12`, also dasselbe Ergebnis. Dieser Mutant lässt sich mit keinem Test töten. Falls die Pipeline ihn trotzdem als überlebt meldet, liegt das an der Äquivalenz und nicht an den Tests.

Ich bitte um den PIT-Bericht in der nächsten Runde, dann prüfe ich die verbleibenden Überlebenden.
