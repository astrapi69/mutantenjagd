Ich habe den Fehler in der Klasse selbst behoben, nicht im Test: In `PasswordPolicy.java:10` steht jetzt `password.length() < 12` statt `< 11`. Damit lehnt die Klasse wie im Javadoc beschrieben alles unter zwölf Zeichen ab. Ausführen konnte ich hier nichts. Ob `rejectsElevenCharacters` jetzt grün ist und PIT alle Mutanten tötet, zeigt erst der nächste Pipeline-Bericht.

Neue Tests habe ich nicht geschrieben. Ich bin die Mutationen, die PIT standardmäßig erzeugt, für jede Zeile durchgegangen. Nach meiner Analyse tötet die vorhandene Testsuite jeden dieser Mutanten:

- **Zeile 10:**
  - Wird `== null` umgedreht, fallen die Tests durch, die ein Passwort akzeptieren sollen.
  - Wird `< 12` zu `<= 12`, schlägt `acceptsTwelveCharacters` fehl.
  - Wird `< 12` zu `>= 12`, schlagen die Tests mit 11 und 12 Zeichen fehl.
- **Zeile 11 und 25 (`return false` → `true`):** `rejectsNull`, `rejectsElevenCharacters` und `rejectsWithoutDigit` schlagen fehl.
- **Schleife (Zeile 15):** Wird `<` zu `<=` oder `i++` zu `i--`, wirft `charAt` eine Exception. Wird die Bedingung umgedreht, läuft die Schleife nie, und die Tests, die ein Passwort akzeptieren sollen, schlagen fehl.
- **Zeile 17 und 20:** Wird `isDigit` oder `isUpperCase` umgedreht, schlagen `rejectsWithoutDigit` bzw. `rejectsWithoutUpperCase` fehl.
- **Zeile 24:** Wird `!digit` oder `!upperCase` umgedreht, lehnt die Klasse gültige Passwörter ab, und die Tests, die ein Passwort akzeptieren sollen, schlagen fehl.
- **Zeile 27/28 (Prüfung des Benutzernamens):**
  - Wird `userName == null` umgedreht, gibt es eine NullPointerException.
  - Wird `isEmpty` umgedreht, schlagen `acceptsWithEmptyUserName` und `rejectsWhenUserNameIsContainedIgnoringCase` fehl.
  - Wird `contains` umgedreht, schlagen die beiden Tests zum Benutzernamen fehl.
  - Wird der Rückgabewert durch `true` oder `false` ersetzt, schlagen die Tests fehl, die das Gegenteil erwarten.

Bleiben im nächsten Bericht doch Mutanten übrig, ergänze ich gezielt Tests dafür.
