Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, ich weiß also nicht, ob alle Mutanten sterben.

**Abweichung zwischen Beschreibung und Code**
- Die Beschreibung verlangt mindestens zwölf Zeichen. Der Code prüft `password.length() < 11` und akzeptiert damit schon elf Zeichen.
- `rejectsPasswordWithElevenCharacters` erwartet nach der Beschreibung Ablehnung und bleibt deshalb rot. Ich habe die Erwartung nicht an den Code angepasst.
- Der Fehler liegt in `PasswordPolicy.java:10`. Die Konstante müsste 12 sein, ich darf diese Datei aber nicht ändern.
- Weil der Test auf dem Original rot ist, kann er den Mutanten `< 11` → `< 12` nicht töten. Dieser Mutant, der den Code der Beschreibung angleicht, überlebt, bis der Fehler behoben ist.
- Ein roter Test im Basislauf kann außerdem dazu führen, dass PIT den Lauf abbricht. Das kommt dann im Pipeline-Bericht.

**Mit `@Tag("ist-verhalten")` gekennzeichnet**

Die Beschreibung sagt dazu nichts, die Erwartungen stammen aus dem Code:
- Der Vergleich mit dem Benutzernamen ignoriert Groß- und Kleinschreibung. Dazu gibt es zwei Tests, einen mit großgeschriebenem Benutzernamen und einen mit großgeschriebenem Teil im Passwort.
- Ein `null`-Benutzername wird ignoriert.
- Ein leerer Benutzername wird ignoriert.

Alle anderen Tests folgen der Beschreibung:
- zwölf Zeichen werden akzeptiert,
- zu kurze und `null`-Passwörter werden abgelehnt,
- ohne Ziffer oder ohne Großbuchstaben wird abgelehnt,
- ein enthaltener Benutzername führt zur Ablehnung, ein nicht enthaltener nicht.
