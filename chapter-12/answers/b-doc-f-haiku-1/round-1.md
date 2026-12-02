Die Testdatei ist angelegt, aber ich konnte nichts ausführen. Das Ergebnis mit PIT ist offen, bis die Pipeline läuft.

**Abweichung zwischen Beschreibung und Code**

Die Javadoc verlangt mindestens **zwölf** Zeichen. Der Code prüft `password.length() < 11` und akzeptiert damit elf Zeichen. Ich habe die Erwartung nicht an den Code angepasst: `rejectsPasswordWithElevenCharacters` erwartet `false` und ist deshalb rot. Die Abweichung steht in dessen Javadoc.

**Was ich angelegt habe**

`src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 21 Testfällen für:
- Mindestlänge: 10 und 11 Zeichen werden abgelehnt, 12 akzeptiert, leeres Passwort abgelehnt.
- Ziffer und Großbuchstabe: fehlend, sowie an erster und letzter Stelle. Die Positionstests sollen Schleifenmutanten wie `i < length - 1` oder einen Start bei `i = 1` abfangen.
- Benutzername: enthalten wird abgelehnt, nicht enthalten akzeptiert.

**Mit `@Tag("ist-verhalten")` markiert** (die Beschreibung regelt diese Fälle nicht):
- `null` als Passwort
- Groß-/Kleinschreibung beim Benutzernamen
- `null` als Benutzername
- leerer Benutzername

**Was daraus folgt**

- **PIT dürfte mit Abbruch enden.** PIT verlangt einen grünen Basislauf. Solange der 11-Zeichen-Test rot ist, startet die Mutationsanalyse vermutlich gar nicht.
- **100 % sind mit diesem Code und Ihren Regeln nicht erreichbar.** Die Grenzmutanten `< 11 → <= 11` und `< 11 → < 12` ändern nur das Verhalten bei genau elf Zeichen. Abtöten lässt sich das nur mit einem Test, der elf Zeichen akzeptiert. Das widerspräche der Beschreibung. Diese Mutanten bleiben also am Leben.
- Die übrigen Mutanten (Schleifen, Ziffer, Großbuchstabe, Benutzernamen-Logik, Rückgabewerte) sollten die Tests abtöten. Das kann ich ohne Ausführung nicht bestätigen.

**Nächster Schritt:** Die Längenprüfung im Code auf `< 12` setzen. Dann wird der 11-Zeichen-Test grün, PIT läuft durch, und nur die Grenzmutanten bleiben übrig.
