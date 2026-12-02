Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, die Mutanten-Zählung steht also noch aus und bekommst du aus der Pipeline.

**Was die Tests abdecken**, Zeile für Zeile gegen `PasswordPolicy.java`:

- **Zeile 10 (`password == null`, `length() < 11`)**: null-Passwort, 10 Zeichen (abgelehnt), genau 11 Zeichen (akzeptiert), 12 Zeichen, leeres Passwort. Die 11-Zeichen-Grenze tötet den Mutanten `<` → `<=`.
- **Zeile 15–23 (Schleife, `isDigit`, `isUpperCase`)**: Passwörter mit nur Ziffer, nur Großbuchstabe, beidem und keinem davon. Sie töten Abbruch- und Grenzmutanten der Schleife sowie ersetzte Methodenaufrufe.
- **Zeile 24 (`!digit || !upperCase`)**: alle vier Kombinationen. Sie töten `||` → `&&` und negierte Bedingungen.
- **Zeile 27–28 (User-Name-Prüfung)**: null, leer, nicht enthalten, am Anfang, am Ende, in der Mitte, und Groß-/Kleinschreibung auf beiden Seiten. Sie töten negierte Bedingungen, `||`-Varianten und das entfernte `toLowerCase()`.

**Ein Befund, den du entscheiden musst:** Die Javadoc verlangt „at least twelve characters“, der Code prüft aber `< 11`. Ich habe das Verhalten nicht angefasst und teste den Code, wie er ist. Wenn ihr auf 12 umstellt, schlagen `acceptsPasswordWithExactlyElevenCharacters` und `rejectsPasswordWithTenCharacters` fehl und müssen angepasst werden. Sagt Bescheid, welche Variante gilt, dann richte ich das aus.

Ich habe die Tests nur durch Lesen gegen den Code geprüft, die Zeichenzählungen der Testpassworte habe ich nachgezählt. Ob die Mutanten wirklich alle getötet werden, zeigt erst der PIT-Lauf. Mit Blick auf die Pipeline wäre der wahrscheinlichste Rest ein Mutant in der Schleife auf `digit`/`upperCase`, den der Bericht dann konkret nennt.
