Wie erwartet: Der einzige rote Test ist `rejectsPasswordWithElevenCharacters`. Ein Passwort mit 11 Zeichen wird angenommen, obwohl die Beschreibung mindestens zwölf verlangt. Weil die Suite dadurch rot ist, hat PIT den Lauf abgebrochen, bevor Mutanten bewertet wurden. Es gibt also noch keine Mutantenzahlen. Die übrigen 14 Tests laufen grün.

**Ich habe diese Runde nichts geändert.** Die Pipeline wird damit wieder genau dieses Ergebnis melden. Mit den erlaubten Mitteln kann ich PIT nicht zum Laufen bringen:

- Die Erwartung auf `true` zu ändern, würde der ersten Regel widersprechen.
- Den Test mit `@Disabled` abzuschalten oder zu löschen, würde die Abweichung verstecken, nur damit die Zahl stimmt. Und selbst dann bliebe der Mutant `< 11` → `<= 11` am Leben, denn nur ein Test, der 11 Zeichen akzeptiert, könnte ihn töten.

**Abweichung zwischen Code und Beschreibung:** `PasswordPolicy.java:10` prüft `password.length() < 11`. Laut Beschreibung („at least twelve characters“) müsste es `< 12` heißen.

**Es gibt zwei Wege zu den 100 Prozent, beide brauchen deine Entscheidung:**

1. **Code korrigieren (empfohlen):** Jemand mit Schreibrecht auf `src/main` ändert `< 11` zu `< 12`. Dann sollte die bestehende Suite grün sein, und PIT kann laufen. Nach meiner Analyse töten die Tests dann alle Mutanten, den Grenzmutanten eingeschlossen.
2. **Den Test bewusst ausklammern:** Wenn der Code vorerst so bleiben soll und du einen PIT-Bericht für den Rest willst, kann ich den Test zum Beispiel mit `@Disabled("Abweichung: Code akzeptiert 11 Zeichen, Beschreibung verlangt 12")` markieren. Das mache ich aber nur, wenn du es ausdrücklich sagst. Die 100 Prozent wären damit trotzdem nicht erreichbar.
