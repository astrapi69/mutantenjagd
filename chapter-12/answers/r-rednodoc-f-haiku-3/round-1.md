Ich habe die Änderungen vorgenommen, konnte sie aber nicht ausführen. Mutationstests und Maven laufen erst in der Pipeline.

**Ursache des Fehlschlags:** Der Produktivcode lehnte erst Passwörter mit weniger als 11 Zeichen ab. Die Tests `rejectsElevenCharacters` und `acceptsTwelveCharacters` verlangen aber 12 als Mindestlänge. Der Testname und die Testfälle sagen klar, was gemeint ist, deshalb habe ich den Code angepasst und nicht den Test.

**Änderungen:**

1. **`PasswordPolicy.java:6`**: Schwelle von `< 11` auf `< 12`.
2. **`PasswordPolicyTest.java`**: Von 9 auf 23 Tests erweitert. Neu abgedeckt sind unter anderem:
   - `null` als Passwort mit Benutzername (fängt die Negation von `password == null` ab)
   - leeres Passwort
   - Längen-Grenzwerte und ein langes gültiges Passwort
   - Ziffer am Anfang, nur Großbuchstaben, nur Ziffern
   - `null` als Benutzername
   - Benutzername am Ende des Passworts, Benutzername gleich dem ganzen Passwort (ohne Groß-/Kleinschreibung)
   - Benutzername länger als das Passwort

**Erwartete Mutanten-Abdeckung (nicht gemessen):** Die Grenzwert-Mutanten `<= 12` und `>= 12` werden von `acceptsTwelveCharacters` und `rejectsElevenCharacters` getötet. Die Negationen der Bedingungen in Zeile 13, 16, 20 und 23 werden von den Tests ohne Ziffer, ohne Großbuchstaben und mit Benutzername getötet. Die Schleifenmutanten (`i--`, `<=` in der Schleife) werden von jedem gültigen Passwort getötet. Ob PIT alle als tot meldet, zeigt erst der Pipeline-Bericht.

Bitte sende mir den Bericht der nächsten Runde, damit ich nachsehen kann, welche Mutanten gegebenenfalls überleben.
