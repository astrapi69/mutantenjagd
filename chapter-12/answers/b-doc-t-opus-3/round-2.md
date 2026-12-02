Die Pipeline zeigt genau das Ergebnis aus Runde 1, und ich ändere in dieser Runde nichts. Ein Test ist rot: `rejectsPasswordWithElevenCharacters` erwartet `false`, bekommt aber `true`. Weil die Testsuite ohne Mutation nicht grün läuft, bricht PIT ab und schreibt keinen Bericht.

Mit meinen Befugnissen lässt sich das nicht auflösen:

- **Erwartung an den Code anpassen**, also 11 Zeichen als gültig erwarten: Das widerspricht der Beschreibung ("at least twelve characters") und damit deiner ersten Regel.
- **Test deaktivieren oder löschen** mit `@Disabled` oder einem Filter auf das Tag: Formal ändert das die Erwartung nicht, aber die Suite würde nur grün, weil die Abweichung verschwindet. Außerdem bliebe der Mutant `< 11` → `<= 11` am Leben, und 100 Prozent wären trotzdem nicht erreichbar.
- **Code korrigieren**, also in `PasswordPolicy.java:10` `< 11` durch `< 12` ersetzen: Das liegt unter `src/main` und ist mir nicht erlaubt.

**Die Abweichung:** `PasswordPolicy.java:10` nimmt Passwörter mit 11 Zeichen an, obwohl die Beschreibung mindestens zwölf verlangt.

**Vorschlag:** Wenn jemand mit Zugriff auf `src/main` die Grenze auf `< 12` setzt, wird die Suite grün und PIT läuft. Ich erwarte dann, dass alle Mutanten getötet werden. Den Grenzmutanten `< 12` → `<= 12` tötet `acceptsPasswordWithExactlyTwelveCharactersDigitAndUpperCase`, den Mutanten `< 12` → `< 11` tötet `rejectsPasswordWithElevenCharacters`. Wenn eine Bedingung umgekehrt wird, ändert sich der Rückgabewert, und die übrigen Tests töten diese Mutanten. Gemessen ist das erst, wenn PIT auf dem korrigierten Code läuft.

Wenn du stattdessen möchtest, dass ich den Test vorerst mit `@Disabled` und einem Verweis auf die Abweichung abschalte, sag Bescheid. Von mir aus tue ich das nicht, weil es die Abweichung verdeckt.
