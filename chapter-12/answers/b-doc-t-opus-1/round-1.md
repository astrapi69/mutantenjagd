Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausführen konnte ich die Tests nicht. **Mit diesem Stand erreicht PIT die 100 Prozent nicht, und das ist so beabsichtigt.**

**Der Code weicht von der Beschreibung ab:** Laut Javadoc braucht ein Passwort „at least twelve characters“. `PasswordPolicy.java:10` prüft aber `password.length() < 11` und nimmt damit schon Passwörter mit 11 Zeichen an.

- Der Test `rejectsPasswordWithElevenCharacters` erwartet nach der Beschreibung, dass ein Passwort mit 11 Zeichen abgelehnt wird. Gegen den aktuellen Code wird er rot. Seine Erwartung habe ich nicht an den Code angepasst.
- Folge für PIT: PIT verlangt, dass alle Tests ohne Mutation grün sind. Mit diesem roten Test wird es den Lauf wahrscheinlich abbrechen, ohne Mutanten zu bewerten.
- Selbst wenn der Test fehlte, käme man nicht auf 100 Prozent: Den Grenzmutanten `< 11` → `<= 11` tötet nur ein Test, der ein Passwort mit 11 Zeichen *akzeptiert*. Das widerspricht der Beschreibung. Ohne gegen die erste Regel zu verstoßen, sind 100 Prozent erst erreichbar, wenn der Code auf `< 12` korrigiert ist. Das liegt außerhalb von `src/test/java`, also nicht bei mir.

**Tests, deren Erwartung nur aus der Beschreibung stammt (ohne Tag):**
- **Länge:** genau 12 Zeichen und länger werden angenommen, 11 Zeichen und deutlich kürzere abgelehnt.
- **Zeichen:** ohne Ziffer, ohne Großbuchstaben oder ohne beides wird abgelehnt. Eine einzelne Ziffer oder ein einzelner Großbuchstabe am Ende reicht.
- **Benutzername:** steht er im Passwort, wird abgelehnt, sonst angenommen.

**Mit `@Tag("ist-verhalten")` markiert, weil die Beschreibung dazu nichts sagt:**
- **Passwort `null`:** wird abgelehnt.
- **Benutzername `null`:** wird ignoriert, das Passwort also angenommen.
- **Leerer Benutzername:** wird ebenfalls ignoriert. Wörtlich gelesen enthält jedes Passwort den leeren String und müsste abgelehnt werden. Der Code macht hier eine Ausnahme, deshalb ist das ein reiner Ist-Wert.
- **Groß- und Kleinschreibung:** Der Code ignoriert sie, wenn er nach dem Benutzernamen sucht.

Ist die Längenprüfung auf `< 12` korrigiert, sollten diese Tests nach meiner Analyse alle Mutanten der Standard-Mutatoren töten. Der Pipeline-Bericht zeigt dann, ob das stimmt.
