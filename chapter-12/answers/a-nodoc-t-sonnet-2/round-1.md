Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ich konnte nichts ausführen, deshalb ist unbekannt, ob die Tests laufen und wie viele Mutanten sie töten. Das zeigt erst der PIT-Bericht der Pipeline.

Die Tests decken diese Fälle ab:
- **Passwort `null` oder leer:** wird abgelehnt.
- **Längengrenze:** 10 Zeichen werden abgelehnt, 11 und 12 akzeptiert.
- **Ziffer und Großbuchstabe:** Fehlt eines von beiden, wird abgelehnt. Das gilt auch, wenn es nur Ziffern oder nur Großbuchstaben gibt.
- **Position:** Ziffer und Großbuchstabe stehen einmal am Anfang und einmal am Ende. Das fängt Fehler an der Schleifengrenze ab.
- **Benutzername `null` oder leer:** Das Passwort wird akzeptiert.
- **Benutzername im Passwort enthalten:** wird abgelehnt, auch wenn er vollständig dem Passwort entspricht.
- **Groß-/Kleinschreibung:** Der Vergleich ignoriert sie, und zwar in beide Richtungen (Passwort mit Großbuchstaben gegen kleingeschriebenen Namen und umgekehrt).
- **Fremder Benutzername:** Das Passwort wird akzeptiert.

Überlebende Mutanten würden wahrscheinlich im Zeichenschleifen-Teil oder bei den Namensvergleichen liegen. Falls der Bericht welche zeigt, schicke ich dir in der nächsten Runde gezielte Ergänzungen.
