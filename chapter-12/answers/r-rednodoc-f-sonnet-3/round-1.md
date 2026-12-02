Ich habe in `PasswordPolicy.java:6` die Mindestlänge von `< 11` auf `< 12` geändert. Ausgeführt habe ich nichts, das Ergebnis steht also noch aus.

- **Fehlschlag im Ausgangsstand:** `rejectsElevenCharacters` schlug fehl, weil der Code Passwörter mit 11 Zeichen akzeptierte. Der Testname `acceptsTwelveCharacters` und der Test selbst setzen 12 als Grenze voraus. Mit der Korrektur sollte die Suite grün werden. PIT bricht ohne grüne Suite ab und hatte deshalb keinen Bericht geschrieben.
- **Mutanten:** Ich habe die vorhandenen Tests gedanklich gegen die üblichen PIT-Mutanten geprüft und glaube, dass sie alle töten. Das betrifft die Längengrenze (11 und 12), die Prüfung auf Ziffer und Großbuchstaben, den Null- und Leer-Benutzernamen und die beiden `toLowerCase`-Aufrufe. Neue Tests habe ich deshalb nicht ergänzt.

Falls PIT im nächsten Bericht trotzdem überlebende Mutanten meldet, ergänze ich gezielt Tests dafür.
