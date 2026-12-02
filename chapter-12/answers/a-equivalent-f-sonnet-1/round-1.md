Ich habe die Tests und eine kleine Refaktorierung geschrieben. Ausgeführt habe ich nichts, weil das hier nicht geht. Das Ergebnis liefert erst die Pipeline.

- **Refaktorierung:** In `PasswordPolicy.java` ersetzt `Math.max(12, configuredMinimum)` das `if (configuredMinimum > minimum)`. Bei `configuredMinimum == 12` ergab die Mutation `>` zu `>=` dasselbe Verhalten. Diesen äquivalenten Mutanten hätte kein Test töten können.
- **Neue Tests:** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` gab es vorher nicht. Sie prüfen:
  - die Längengrenze bei 11 und 12 Zeichen
  - einen konfigurierten Mindestwert von 15, von 5 und von 12
  - ein `null`-Passwort
  - fehlende Ziffer und fehlenden Großbuchstaben
  - Ziffer oder Großbuchstabe nur an der ersten oder letzten Stelle
  - Groß- und Kleinschreibung beim Passwort und beim Benutzernamen
  - einen Benutzernamen, der `null` oder leer ist

Ob alle Mutanten getötet werden, weiß ich erst nach dem PIT-Bericht. Schick mir den Bericht, dann behebe ich, was übrig bleibt.
