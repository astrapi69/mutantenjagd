Ich habe `PasswordPolicyTest` angelegt. Ausgeführt habe ich nichts, das Ergebnis kommt aus der Pipeline.

**Abweichung zwischen Beschreibung und Code:**
- Die Beschreibung verlangt mindestens zwölf Zeichen.
- Der Code prüft `password.length() < 11` (`PasswordPolicy.java:10`) und lässt damit Passwörter mit elf Zeichen durch.
- `rejectsPasswordWithElevenCharacters` erwartet laut Beschreibung `false` und bleibt deshalb rot.
- Ich habe weder den Test an den Code angepasst noch den Code geändert. Die Korrektur wäre `< 12`.
- Ein roter Test kann die PIT-Messung stören. PIT bricht je nach Konfiguration ab, wenn ein Test schon ohne Mutation fehlschlägt. Das bewerte ich erst im Bericht der Pipeline.

**Tests mit `@Tag("ist-verhalten")`:** Die Beschreibung sagt dazu nichts, die Erwartung stammt aus dem Code.
- `null` als Passwort wird abgelehnt.
- `null` als Benutzername wird ignoriert.
- Ein leerer Benutzername wird ignoriert.
- Die Prüfung auf den Benutzernamen ignoriert Groß- und Kleinschreibung, im Passwort wie im Benutzernamen (zwei Tests).

**Übrige Tests, aus der Beschreibung abgeleitet:**
- Die Längengrenze prüfe ich mit zwölf Zeichen (akzeptiert), mit elf Zeichen (abgelehnt) und mit einem kurzen und einem längeren Passwort.
- Für die Zeichenklassen fehlt jeweils die Ziffer, der Großbuchstabe oder beides.
- Die Ziffer steht einmal ganz am Ende und der Großbuchstabe ganz vorn, und einmal umgekehrt. Das deckt die Schleifengrenzen ab.
- Enthält das Passwort den Benutzernamen, wird es abgelehnt. Enthält es ihn nicht, wird es akzeptiert.

Ob alle Mutanten getötet werden, weiß ich erst nach dem PIT-Lauf.
