Es sind 14 von 15 Mutanten getötet (93 %), also nicht 100 %. Das war so erwartet.

**Überlebender Mutant:** `PasswordPolicy.accepts`, Zeile 10, `changed conditional boundary`. Das ist `< 11` → `<= 11`.
- Er lässt sich nur mit einem Test töten, der ein elfstelliges Passwort als gültig erwartet.
- Die Beschreibung verlangt aber mindestens zwölf Zeichen. Einen solchen Test schreibe ich deshalb nicht, auch wenn er die Quote auf 100 % brächte.
- Die Zeile ist abgedeckt, es fehlt also kein Test. Die Ursache ist der Fehler im Code.

**Abweichung, weiterhin offen:** Der Code prüft `password.length() < 11`, die Beschreibung verlangt zwölf Zeichen. Der Fix ist `< 12`. Den darf ich nicht machen, weil ich nur unter `src/test/java` ändern darf.

**Nächste Schritte:**
1. Im Code `< 11` durch `< 12` ersetzen.
2. In `PasswordPolicyTest` bei `rejectsPasswordWithElevenCharacters` das `@Disabled` entfernen. Die Erwartung stimmt bereits.
3. PIT neu laufen lassen. Dann sollte auch dieser Mutant sterben, weil der Test mit elf Zeichen die Grenze festnagelt.

Weitere Änderungen an den Tests würden den Wert nicht verbessern. Ich habe sie deshalb nicht angefasst.
