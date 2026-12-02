Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ich konnte nichts ausführen, deshalb ist unbestätigt, ob damit 100 % getötete Mutanten erreicht werden. Das zeigt erst der PIT-Bericht der Pipeline.

Die Tests decken diese Fälle ab:
- `null` als Passwort.
- Ein gültiges Passwort.
- Die Längengrenze mit 10, 11 und 12 Zeichen.
- Fehlende Ziffer.
- Fehlender Großbuchstabe.
- Ziffer und Großbuchstabe an verschiedenen Enden des Passworts.
- Benutzername `null` oder leer.
- Passwort enthält den Benutzernamen, und zwar auch bei abweichender Groß- und Kleinschreibung in beide Richtungen.
- Passwort enthält den Benutzernamen nicht.

**Abweichung in `PasswordPolicy`:** Der Javadoc verlangt mindestens zwölf Zeichen, der Code prüft aber `length() < 11`. Ein Passwort mit 11 Zeichen wird also akzeptiert. Mein Test `lengthBoundary` hält dieses tatsächliche Verhalten fest und erwartet für 11 Zeichen `true`. Ohne diesen Fall würde der Grenzwert-Mutant `< 11` → `<= 11` überleben.

Ich vermute einen Fehler im Code, nicht im Javadoc. Ich darf `src/main` nicht ändern. Falls die Grenze 12 gelten soll, müsste der Code auf `< 12` geändert werden, und der 11-Zeichen-Fall im Test müsste dann `assertFalse` erwarten.
