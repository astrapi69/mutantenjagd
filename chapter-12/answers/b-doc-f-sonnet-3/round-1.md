Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, die Tests und PIT liefen also nicht. Dass alle Mutanten getötet werden, ist deshalb eine Erwartung und kein Messergebnis.

**Abweichung zwischen Code und Beschreibung:** Die Beschreibung verlangt mindestens zwölf Zeichen. Der Code in `PasswordPolicy.java:10` prüft `length() < 11` und nimmt damit schon Passwörter mit elf Zeichen an. Der Test `rejectsPasswordWithElevenCharacters` erwartet wie in der Beschreibung `false` und bleibt rot, bis der Code auf `< 12` geändert wird. Den Code habe ich nicht angefasst, und die Erwartung habe ich nicht angepasst.

**Nur aus dem Code abgelesen:** Die Beschreibung sagt nichts dazu, ob der Benutzername ohne Beachtung der Groß- und Kleinschreibung verglichen wird. Sie sagt auch nichts dazu, wie `null` oder ein leerer Benutzername behandelt werden. Vier Tests stützen sich nur auf den Code und tragen `@Tag("ist-verhalten")`:
- `userNameMatchIgnoresCaseWhenPasswordIsUpperCase`
- `userNameMatchIgnoresCaseWhenUserNameIsUpperCase`
- `nullUserNameIsIgnored`
- `emptyUserNameIsIgnored`

**Die übrigen zwölf Tests** folgen der Beschreibung:
- Länge: genau zwölf Zeichen, länger als zwölf, zu kurz und `null` als Passwort.
- Ziffer und Großbuchstabe: jeweils fehlend, beides fehlend, sowie Ziffer oder Großbuchstabe als letztes Zeichen. Die letzten beiden Fälle sollen Mutanten an der Schleifengrenze töten.
- Benutzername: im Passwort enthalten und nicht enthalten.

Den Bericht der Pipeline schaue ich mir in der nächsten Runde an.
