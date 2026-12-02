Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, die Pipeline muss also zeigen, ob die Tests kompilieren und alle Mutanten töten.

**Was die Tests abdecken, nach Mutantentyp:**

- **Längengrenze (`length() < 11`):** 11 Zeichen wird akzeptiert, 10 abgelehnt. Das tötet Mutanten wie `<10`, `<12`, `<=11` und `>=11`. Dazu kommen `null` und leeres Passwort.
- **Schleife über die Zeichen:** Groß- und Ziffer stehen jeweils nur an der letzten Position oder nur an ungeraden Indizes. So fallen Mutanten wie `i < length - 1`, `i += 2` und `i--` auf.
- **Groß-/Ziffernprüfung (`!digit || !upperCase`):** Jede Kombination wird einzeln geprüft, also nur Ziffer, nur Großbuchstabe, keines von beiden und beides.
- **Benutzername:** `null` und leer werden akzeptiert. Enthaltener Name wird abgelehnt, auch bei abweichender Groß-/Kleinschreibung in beiden Richtungen. Nicht enthaltener Name wird akzeptiert. Das tötet Mutanten an `toLowerCase()` und an der Negation von `contains`.
- **Rückgabewerte:** Jeder Ablehnungspfad und der Akzeptanzpfad wird getestet, damit `return true`/`return false`-Mutanten auffallen.

**Eine Auffälligkeit, die du prüfen solltest:** Der Javadoc der Klasse sagt „at least twelve characters“, der Code prüft aber `< 11`. Die Tests pinnen das aktuelle Verhalten fest (11 Zeichen werden akzeptiert), weil sonst die Längen-Mutanten nicht getötet werden. Ich habe `PasswordPolicy.java` nicht angefasst. Falls 12 die gewollte Regel ist, ist das ein Bug im Code, und die Tests müssten dann angepasst werden.

Der Bericht von PIT wird zeigen, ob alle Mutanten getötet sind. Falls nicht, nenne ich dir in der nächsten Runde die überlebenden Mutanten aus dem Bericht und passe die Tests an.
