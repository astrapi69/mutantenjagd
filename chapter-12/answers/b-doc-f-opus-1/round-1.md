Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt ist noch nichts. Ein Test wird rot sein, und zwar mit Absicht.

## Abweichung zwischen Beschreibung und Code

Die Javadoc fordert „at least twelve characters“. Der Code prüft in `PasswordPolicy.java:10` aber `password.length() < 11`. Er nimmt also schon ein Passwort mit 11 Zeichen an.

Der Test `rejectsElevenCharacters` erwartet laut Beschreibung `false` für `"Abcdefghij1"` mit 11 Zeichen und wird gegen den jetzigen Code **rot** sein. Die Erwartung habe ich nicht an den Code angepasst. Die Korrektur wäre im Code `< 12`. Den Code habe ich nicht geändert, weil du nur Tests verlangt hast.

**Folge für PIT:** PIT verlangt, dass alle Tests vor dem Mutieren grün sind. Solange der rote Test drin ist, bricht der Lauf in der Pipeline wahrscheinlich mit „tests did not pass without mutation“ ab, statt eine Quote zu melden. Die 100 Prozent sind erst erreichbar, wenn die Abweichung behoben ist. Dafür muss entweder der Code die Grenze 12 bekommen, oder ihr entscheidet, dass die Beschreibung falsch ist. Diese Entscheidung liegt bei dir.

Auf den korrigierten Code passen alle Tests. Die Grenzmutante `<` → `<=` stirbt dann durch den Test mit 11 Zeichen. Der Test mit 12 Zeichen tötet sie heute schon nicht, weil der jetzige Code mit `<= 11` dasselbe Ergebnis liefert wie die Beschreibung.

## Abdeckung der Beschreibung (ohne Tag)
- **Länge:** Grenzen bei 10, 11 und 12 Zeichen sowie ein langes Passwort.
- **Ziffer:** Passwort ohne Ziffer, Ziffer an der ersten und an der letzten Stelle. Die Fälle an den Rändern sind für die Mutanten in der Schleife da.
- **Großbuchstabe:** Passwort ohne Großbuchstaben, Großbuchstabe an der ersten und an der letzten Stelle, Passwort ganz ohne Ziffer und Großbuchstaben.
- **Benutzername:** Passwort mit dem Benutzernamen wird abgelehnt, Passwort ohne ihn angenommen.

## Mit `@Tag("ist-verhalten")` gekennzeichnet
Zu diesen Fällen sagt die Beschreibung nichts, die Erwartungen stammen nur aus dem Code:
- `null` als Passwort ergibt `false` ohne Exception.
- `null` oder ein leerer String als Benutzername: Die Namensregel greift dann nicht. Streng genommen „enthält“ jedes Passwort den leeren String.
- Der Benutzername wird ohne Rücksicht auf Groß- und Kleinschreibung gesucht, in beiden Richtungen getestet: Passwort groß geschrieben, Name klein und umgekehrt. Damit sterben die Mutanten, die einen der beiden `toLowerCase()`-Aufrufe entfernen.

Den PIT-Bericht aus der Pipeline werte ich in der nächsten Runde aus.
