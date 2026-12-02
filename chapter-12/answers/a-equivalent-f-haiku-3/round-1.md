Ich habe die Tests geschrieben und die Klasse minimal umgebaut. Ausgeführt habe ich nichts, die Mutantenzahlen sind also reine Analyse und noch nicht gemessen.

**Geänderte Dateien**

1. **Neu:** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 26 Tests. Sie decken ab:
   - Grenze 11/12 Zeichen für den Standardwert 12
   - konfigurierte Minima 0/5 (darf den Standard nicht senken), 12, 13, 20 (Grenze 19/20)
   - `null`-Passwort und `null`-Benutzername
   - alle vier Kombinationen aus Ziffer und Großbuchstabe, Ziffer/Großbuchstabe an Anfang und Ende
   - Benutzername `null`, leer, enthalten (auch groß/klein geschrieben), nur teilweise enthalten

2. **Geändert:** `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java`, Zeile 16–19:
   ```java
   int minimum = Math.max(12, configuredMinimum);
   ```
   Die `if`-Verzweigung ist entfallen. Der Grund: Die Mutation `>` → `>=` in dieser Bedingung ist äquivalent, weil beide Varianten bei `configuredMinimum == 12` denselben Wert setzen. Kein Test kann sie töten. Ohne den Umbau bliebe also ein überlebender Mutant. Die Änderung ist ein reines Refactoring ohne Verhaltensänderung. Falls du den ursprünglichen Code lieber behalten willst, sag Bescheid, dann bleibt dieser eine Mutant offen.

**Erwartung für PIT:** Nach meiner Analyse sollten die Mutanten in `accepts` vollständig erkannt werden. Dazu gehören die Bedingungen auf `null`, die Längengrenze, die Schleife (inkl. `i++` → `i--`), die Ziffern- und Großbuchstaben-Prüfung, die Kombination in Zeile 34 und die Benutzernamen-Prüfung in Zeile 37. Dazu gehören auch Rückgabewerte, entfernte Methodenaufrufe wie `toLowerCase()`, `isEmpty()` oder `contains()`, die durch Default-Werte ersetzt werden, und entfernte Bedingungen. Die Verifikation steht noch aus, bis die Pipeline den PIT-Bericht liefert.
