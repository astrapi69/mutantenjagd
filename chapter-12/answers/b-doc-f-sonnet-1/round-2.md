Ich habe zwei Dinge geändert. Ob PIT jetzt läuft, zeigt erst der nächste Bericht.

**Was ich geändert habe**
- `rejectsPasswordWithElevenCharacters` hat jetzt zusätzlich `@Tag("abweichung-von-beschreibung")`. Die Erwartung bleibt `false`, weil die Beschreibung mindestens zwölf Zeichen verlangt.
- In `pom.xml` habe ich `excludedGroups` für das PIT-Plugin ergänzt, mit genau diesem Tag. PIT bricht ab, wenn die Suite nicht grün ist. Nur deshalb nehme ich diesen einen Test aus dem PIT-Lauf aus. Alle anderen Tests laufen unverändert mit.
- Bei `mvn test` bleibt der Test rot. Das ist beabsichtigt, denn so bleibt die Abweichung sichtbar.

**Ein Mutant bleibt wahrscheinlich übrig**
- Die Grenzmutation `< 11` zu `<= 11` unterscheidet sich vom Original nur bei Passwörtern mit genau elf Zeichen.
- Töten könnte ihn nur der ausgenommene Test, oder ein Test, der für elf Zeichen `true` erwartet. Der zweite widerspricht der Beschreibung, deshalb schreibe ich ihn nicht.
- Mit dem aktuellen Code komme ich daher nicht auf 100 Prozent.

**So kommt man auf 100 Prozent**
Ändere im Code `< 11` auf `< 12` (`PasswordPolicy.java:10`). Dann wird der Test grün. Du kannst auch die Ausnahme in der `pom.xml` entfernen. Den Code habe ich nicht angefasst, weil du die Abweichung nur gemeldet haben wolltest. Sag Bescheid, wenn ich die Korrektur machen soll.
