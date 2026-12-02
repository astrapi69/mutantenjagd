Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, auch keine Tests und kein PIT.

**Abweichung zwischen Beschreibung und Code:**
- Die Beschreibung verlangt mindestens zwölf Zeichen.
- Der Code prüft `password.length() < 11` und lässt damit schon elf Zeichen durch.
- `rejectsPasswordWithElevenCharacters` erwartet, was die Beschreibung sagt, und bleibt deshalb rot, bis der Code korrigiert ist. Ich habe die Erwartung nicht an den Code angepasst.

**100 % getötete Mutanten sind so nicht erreichbar:**
- Der Mutant `< 11` → `<= 11` lässt sich nur mit einem Test töten, der ein elfstelliges Passwort als gültig erwartet. Das widerspricht der Beschreibung, deshalb schreibe ich so einen Test nicht.
- Mit dem Fix `< 12` ist das Ziel vermutlich erreichbar. Den Fix darf ich nicht machen, weil ich nur unter `src/test/java` ändern darf.

**Mit `@Tag("ist-verhalten")` gekennzeichnet**, weil die Beschreibung dazu nichts sagt:
- Ein `null`-Passwort wird abgelehnt.
- Ein `null`- oder leerer Benutzername wird ignoriert.
- Der Vergleich mit dem Benutzernamen ignoriert Groß- und Kleinschreibung, und zwar sowohl beim Passwort als auch beim Benutzernamen.

Die übrigen Tests stützen sich auf die Beschreibung:
- die Längengrenze (zehn und zwölf Zeichen sowie ein kurzes Passwort),
- Ziffer und Großbuchstabe jeweils fehlend oder nur am Rand des Passworts,
- der Benutzername ist enthalten oder nicht enthalten.

Den PIT-Bericht sehe ich in der nächsten Runde.
