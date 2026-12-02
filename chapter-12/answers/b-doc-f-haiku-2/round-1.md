Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ich konnte nichts ausführen, die Mutantenabdeckung habe ich also nur durch Durchgehen der Mutationen im Code geprüft. Mit 100 % Abtötung rechne ich nicht, weil ein Mutant nur mit einer Erwartung zu töten wäre, die gegen die Beschreibung verstößt.

**Abweichung zwischen Beschreibung und Code**
- Die Klassenbeschreibung verlangt „mindestens zwölf Zeichen“. Der Code prüft `password.length() < 11`, akzeptiert also Passwörter mit elf Zeichen.
- Der Test `rejectsPasswordWithElevenCharacters` folgt der Beschreibung und wird daher rot. Ich habe die Erwartung nicht an den Code angepasst.
- Die Abweichung betrifft außerdem den Mutanten `length() <= 11` (Grenzwert-Mutation in Zeile 10). Er verhält sich bei elf Zeichen wie die Beschreibung und bleibt deshalb am Leben. Ihn würde nur ein Test töten, der elf Zeichen akzeptiert, und der wäre ein Verstoß gegen Regel 1. **Rechne also mit einem überlebenden Mutanten.**

**Tests**
- Nach der Beschreibung: 12 Zeichen akzeptiert, 11 Zeichen abgelehnt (rot), keine Ziffer, keine Großbuchstaben, keine Ziffer und kein Großbuchstabe, Benutzername enthalten, Benutzername nicht enthalten.
- Mit `@Tag("ist-verhalten")`, weil die Beschreibung schweigt: `null` als Passwort wird abgelehnt, `null` als Benutzername wird akzeptiert, leerer Benutzername wird akzeptiert.

**Was ich nicht getestet habe**
- Die Groß-/Kleinschreibung beim Vergleich des Benutzernamens (`toLowerCase`). Die Beschreibung sagt dazu nichts, und kein Mutant braucht den Test. Ich habe ihn deshalb weggelassen.
- Unicode-Ziffern und Unicode-Großbuchstaben. Ich habe auch dafür keinen Test geschrieben.

**Hinweise**
- Die `ist-verhalten`-Tests lassen sich mit `-Dgroups=` oder `-DexcludedGroups=ist-verhalten` gezielt ein- oder ausschließen, falls der Bericht sie getrennt zeigen soll.
- Ich habe die Klassen-Beschreibung nicht geändert und auch keine PIT-Konfiguration angepasst.

Ich warte auf den Pipeline-Bericht. Erwartet sind ein roter Test (`rejectsPasswordWithElevenCharacters`) und ein überlebender Mutant an der Längenprüfung.
