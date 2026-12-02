Die Pipeline zeigt die erwartete Lage: **Ein Test ist rot, und deshalb ist PIT abgebrochen. Es gibt noch keine Zahl zu getöteten Mutanten.** Ich ändere in dieser Runde nichts an den Tests.

## Was der Bericht zeigt

- 13 von 14 Tests sind grün. Rot ist nur `rejectsPasswordWithElevenCharacters` mit „expected: <false> but was: <true>“. Der Code nimmt also ein Passwort mit elf Zeichen an, obwohl die Beschreibung mindestens zwölf verlangt.
- PIT bricht ab mit „Mutation testing requires a green suite“ und schreibt deshalb keinen Bericht.

## Warum ich den Test nicht ändere

Ich hätte drei Möglichkeiten, die Suite grün zu bekommen. Jede verstößt gegen deine Regeln:

- **Die Erwartung auf `true` drehen:** Damit würde ich die Erwartung an den Code anpassen. Das verbietet Regel 1.
- **Den Test löschen oder mit `@Disabled` abschalten:** Damit verschwindet die gemeldete Abweichung aus der Suite. PIT würde dann zwar laufen, aber die Mutante an der Längengrenze (`<` zu `<=`) bliebe trotzdem am Leben. Die 100 Prozent wären so also auch nicht erreichbar.
- **Den Fehler in `src/main` beheben:** Dort darf ich nichts ändern.

**Unter den gegebenen Regeln komme ich nicht auf 100 Prozent.** Die Abweichung liegt im Code, nicht in den Tests.

## Was du entscheiden musst

1. **Der Code ist falsch:** In `PasswordPolicy.java:10` gehört `< 11` geändert zu `< 12`. Danach werden alle 14 Tests grün und PIT läuft. Nach meiner Analyse töten die Tests dann alle Mutanten der Standard-Mutatoren, auch die an der Längengrenze. Den Lauf habe ich nicht ausgeführt; das zeigt erst der nächste Bericht.
2. **Die Beschreibung ist falsch und elf Zeichen sind gewollt:** Dann muss zuerst die Beschreibung (das Javadoc der Klasse) angepasst werden. Erst danach passe ich den Test an. Bis dahin bleibt die Erwartung „zwölf Zeichen“ stehen.

Sag mir, welcher Fall zutrifft, oder ändere den Code selbst. Danach kann die Pipeline PIT ausführen.
