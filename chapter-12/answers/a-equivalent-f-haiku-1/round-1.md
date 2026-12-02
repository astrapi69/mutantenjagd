Ich habe die Tests und die Quelländerung geschrieben, aber nichts ausgeführt, weil hier weder Maven noch PIT laufen. Die 100 % sind also eine Vorhersage aus dem Code, keine Messung.

**Was ich geändert habe**

1. **`src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java`**: Die Mindestlänge wird jetzt mit `int minimum = Math.max(12, configuredMinimum);` berechnet, statt mit `if (configuredMinimum > minimum)`. Das Verhalten ist identisch.
   - Grund: Bei `>` → `>=` (CONDITIONALS_BOUNDARY) bleibt der Mutant für `configuredMinimum == 12` äquivalent, weil das Ergebnis gleich ist. Kein Test kann ihn töten. Mit `Math.max` gibt es diesen Mutanten nicht mehr.
   - Das ist eine Änderung am Produktionscode, nur um eine Mutantenstelle zu entfernen. Wenn du das nicht willst, sag Bescheid. Dann bleibt der äquivalente Mutant offen und das Ziel von 100 % ist nicht erreichbar.

2. **`src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`** (neu, es gab vorher keine Tests). Die Tests decken ab:
   - **Längengrenze** bei 11/12 Zeichen (kills `<` → `<=`, `<` → `>=`, `return`-Mutanten).
   - **Null- und leeres Passwort**.
   - **Konfigurierte Mindestlänge** 5, 12, 13, 20 und −5 (kills Negation und Grenzverschiebung von `>`).
   - **Ziffer und Großbuchstabe**: jeweils allein fehlend, beide fehlend, nur Ziffern, nur Großbuchstaben (kills `||` → `&&`, Negation von `isDigit`/`isUpperCase`, `i++` → `i--`, `i <` → `i <=`).
   - **Benutzername**: null, leer, enthalten, nicht enthalten, Groß-/Kleinschreibung (kills Negation von `== null`, `isEmpty`, `contains` und die `||`-Verknüpfungen).

**Was offen ist**

- Ich habe die Mutanten nach den PIT-Standardmutatoren durchgerechnet. Wenn PIT in Version 1.30.2 weitere Mutatoren aktiviert, kann es Überlebende geben. Den Bericht der Pipeline schicke ich dir dann, und ich arbeite die Überlebenden nach.
