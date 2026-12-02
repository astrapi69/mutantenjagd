Ich habe die Tests geschrieben und einen Fehler in `PasswordPolicy` behoben. Ausgeführt habe ich nichts, ob alle Mutanten sterben, zeigt erst der PIT-Bericht.

**Fehlerkorrektur:** Das Javadoc verlangt mindestens zwölf Zeichen, der Code prüfte aber `< 11`. Ich habe das auf `< 12` geändert. Falls die 11 Absicht war, musst du die Änderung zurücknehmen und den Test `rejectsElevenCharacters` anpassen.

**Tests:** Sie stehen in `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Sie decken diese Fälle ab:
- **Länge:** Genau 12 Zeichen werden akzeptiert, 11 Zeichen und `null` abgelehnt. Das fängt Mutanten an der Längengrenze und am Null-Check ab.
- **Ziffer und Großbuchstabe:** Ohne Ziffer oder ohne Großbuchstaben wird abgelehnt. Ein Passwort, dessen Ziffer und Großbuchstabe erst am Ende stehen, wird akzeptiert. Das fängt Mutanten an den Flags, der `||`-Verknüpfung und der Schleife ab.
- **Benutzername:** `null` und ein leerer Name werden akzeptiert, enthält das Passwort den Namen, wird abgelehnt. Für die Groß-/Kleinschreibung gibt es zwei Fälle, einen mit großgeschriebenem Namen und einen mit großgeschriebenem Passwort. So wird jedes `toLowerCase()` einzeln geprüft.
