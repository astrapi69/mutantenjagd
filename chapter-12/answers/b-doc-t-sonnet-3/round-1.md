Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

**Abweichung zwischen Beschreibung und Code:**
- Die Beschreibung verlangt mindestens zwölf Zeichen.
- Der Code prüft `password.length() < 11` und lässt damit schon Passwörter mit elf Zeichen durch.
- `rejectsPasswordWithElevenCharacters` erwartet nach der Beschreibung die Ablehnung und bleibt deshalb rot. Ich habe die Erwartung nicht an den Code angepasst.
- Der Fehler liegt in `PasswordPolicy.java`, Zeile 10. Dort müsste die Grenze `< 12` lauten. Ich darf die Datei nicht ändern.
- Der Mutant an dieser Grenze wird von den anderen Tests allein nicht getötet. Die Pipeline wird ihn wohl melden, solange der Code nicht korrigiert ist.

**Mit `@Tag("ist-verhalten")` gekennzeichnet**, weil die Beschreibung dazu nichts sagt und ich die Erwartung nur aus dem Code habe:
- Ein `null`-Passwort wird abgelehnt.
- Ein `null`-Benutzername wird akzeptiert.
- Ein leerer Benutzername wird akzeptiert.
- Der Vergleich mit dem Benutzernamen ignoriert die Groß- und Kleinschreibung. Dazu gibt es zwei Tests, einen für das Passwort und einen für den Benutzernamen.

Alle übrigen Tests folgen der Beschreibung. Sie decken genau zwölf Zeichen, ein zu kurzes Passwort, fehlende Ziffer, fehlenden Großbuchstaben, beides fehlend und den enthaltenen Benutzernamen ab. Dazu kommen Ziffer und Großbuchstabe am Anfang und am Ende des Passworts.
