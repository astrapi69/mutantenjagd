Ich habe die Änderungen vorgenommen, aber nichts ausgeführt, weil ich hier keine Tests, Maven oder PIT starten kann. Die Ergebnisse kommen mit dem Pipeline-Bericht der nächsten Runde.

**Ursache des roten Tests:** Die Klasse prüfte `< 11`, die Tests `rejectsElevenCharacters` und `acceptsTwelveCharacters` erwarten aber eine Mindestlänge von 12. Ich habe deshalb den Code angepasst und nicht den Test. Das ist eine Annahme über die gewünschte Regel; falls 11 Zeichen gelten sollen, müssen die Tests stattdessen geändert werden.

**Änderungen:**
- `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java`: Konstante `MIN_LENGTH = 12` eingeführt, die Längenprüfung nutzt sie.
- `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`: 12 neue Tests, die die Mutatoren abdecken sollen:
  - Längengrenzen: 10 Zeichen, leeres Passwort, langes gültiges Passwort
  - Ziffer/Großbuchstabe einzeln fehlend, auch in Kombination, plus Positionen am Ende
  - Benutzername: gleich dem Passwort, länger als das Passwort, am Anfang enthalten, `null`

**Abgedeckte Mutatoren (PIT-Defaults), soweit per Lesen geprüft:** Grenzwert `<`/`<=`, Negation von Bedingungen, Ersetzen von Bedingungen durch `true`/`false`, Inkrement `i++`, Operatoren in `!digit || !upperCase` und in der Benutzernamenprüfung, `toLowerCase()`/`isEmpty()`-Aufrufe sowie Konstanten-Rückgaben. Ob PIT tatsächlich 100 % erreicht, zeigt erst der Pipeline-Lauf.

Falls PIT in der nächsten Runde Überlebende meldet, schicke mir den Bericht (`mutations.xml` bzw. die Liste der nicht erkannten Mutanten) und ich ergänze gezielt Tests.
