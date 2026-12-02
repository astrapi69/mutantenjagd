Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, Tests und PIT laufen erst in der Pipeline.

**Wichtig: Es gibt keine Beschreibung der Klasse.** Im Projekt finden sich weder README noch Doku-Datei, und `PasswordPolicy` hat kein Javadoc. Deshalb ist jede Erwartung aus dem Code abgelesen, und alle 18 Tests tragen `@Tag("ist-verhalten")`. Aus dem gleichen Grund habe ich keine Abweichung zwischen Code und Beschreibung melden können. Wenn du mir die Beschreibung gibst, prüfe ich die Erwartungen dagegen und entferne die Tags, wo sie gedeckt sind.

**Verhalten laut Code:**
- `null` oder weniger als 11 Zeichen: abgelehnt.
- Ohne Ziffer oder ohne Großbuchstaben: abgelehnt.
- Ein Benutzername, der im Passwort vorkommt (Groß-/Kleinschreibung egal), führt zur Ablehnung. `null` oder leerer Benutzername wird ignoriert.

**Warum die Tests die PIT-Mutanten töten sollten:**
- **Längengrenze** (`< 11`): Tests mit 10 und 11 Zeichen decken Grenzverschiebung, Negation und Konstantenänderung ab.
- **Initialwerte `digit`/`upperCase`**: Die Tests „ohne Ziffer“ und „ohne Großbuchstaben“ sind jeweils die einzigen, die ein auf `true` gesetztes Flag entdecken.
- **Negation von `isDigit`/`isUpperCase`**: Die Tests mit nur Kleinbuchstaben und nur Ziffern prüfen beide Richtungen.
- **Negation von `!digit || !upperCase`**: Je ein Test mit nur einer fehlenden Eigenschaft prüft jeden Teilausdruck einzeln.
- **Schleife** (Inkrement, Grenze, `charAt`): Jeder gültige Passwort-Test läuft die ganze Schleife durch.
- **Benutzername-Prüfung**: Tests für `null`, leer, enthalten, nicht enthalten, Groß-/Kleinschreibung, Gleichheit und Länge über dem Passwort decken `== null`, `isEmpty()` und `contains` ab.
- **Rückgabewerte**: Jede `true`- und `false`-Rückgabe hat einen Test, der den Wert umkehrt.

**Offene Punkte:**
- Ob der Code kompiliert und alle Mutanten tatsächlich sterben, weiß ich erst nach dem PIT-Lauf. Die Tests nutzen nur `org.junit.jupiter.api` und sind mit JUnit 6 aus dem Aggregator-Artefakt kompatibel.
- Beim Lesen des Codes fällt auf: `Character.isDigit` und `isUpperCase` akzeptieren auch Unicode-Ziffern und -Großbuchstaben. Das ist kein Widerspruch zu einer Beschreibung, die ich kenne, aber falls die Regel ASCII meint, wäre das eine Abweichung.
