Ich habe in `PasswordPolicy.java` die Mindestlänge von `< 11` auf `< 12` geändert. Ich konnte nichts ausführen, daher sind weder die Tests noch PIT gelaufen.

**Ursache:** Die Klassendokumentation verlangt mindestens zwölf Zeichen. Die Prüfung ließ aber schon elf durch. Deshalb schlug `rejectsElevenCharacters` fehl. PIT brach ab, weil die Testsuite vor der Mutation nicht grün war. Deshalb gab es auch keinen Bericht.

**Mutanten:** Ich habe die vorhandenen Tests gedanklich gegen die zu erwartenden Mutanten geprüft. Ich gehe davon aus, dass sie alle getötet werden. Das betrifft:
- die Längengrenze, mit den Tests für elf und zwölf Zeichen
- die Prüfungen auf Ziffer und Großbuchstaben
- die Schleifengrenzen
- den `null`-Fall und den Fall des leeren Benutzernamens
- die beiden `toLowerCase()`-Aufrufe, über den Test mit `"aLICE"`
- die Negation bei `contains`

Ich habe deshalb keine neuen Tests ergänzt. Falls PIT im nächsten Bericht doch Überlebende meldet, ergänze ich gezielt Tests dafür.
