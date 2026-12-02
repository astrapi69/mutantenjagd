Ich habe `PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, die Abdeckung der Mutanten ist also nur von Hand hergeleitet.

**Wichtig zur Beschreibung:** Die Klasse hat keine Beschreibung im Projekt. Es gibt kein Javadoc, keine Spezifikation und keine README, und die Suche nach „PasswordPolicy“ und „Passwort“ hat nur die Klasse selbst gefunden. Deshalb habe ich **jeden** Test mit `@Tag("ist-verhalten")` markiert. Abweichungen zwischen Code und Beschreibung kann ich nicht melden, weil es keine Beschreibung gibt.

Aus dem Code abgelesen sind diese Regeln:
- Passwort darf nicht `null` sein und braucht mindestens 11 Zeichen.
- Es braucht mindestens eine Ziffer (`Character.isDigit`) und einen Großbuchstaben (`Character.isUpperCase`).
- Der Benutzername darf nicht im Passwort vorkommen, ohne Groß-/Kleinschreibung zu beachten. `null` oder leer wird ignoriert.

**Abdeckung der Mutanten (von Hand geprüft):**
- Grenzwert `< 11`: Tests mit Länge 10 (abgelehnt) und 11 (akzeptiert).
- Negation der `null`-Prüfungen für Passwort und Benutzername: jeweils ein Test.
- Negation von `isDigit`/`isUpperCase` und `||` → `&&`: Tests, bei denen nur eine der beiden Bedingungen fehlt.
- Schleifengrenzen (`i <= length`, `i--`, Auslassen des letzten Zeichens): Ziffer und Großbuchstabe jeweils als erstes bzw. letztes Zeichen.
- `isEmpty` und `contains` negiert oder entfernt: Tests mit leerem Benutzernamen, mit enthaltenem und nicht enthaltenem Benutzernamen.
- `toLowerCase` auf Passwort oder Benutzername entfernt: Tests in beide Richtungen.
- Rückgabewerte `true`/`false` vertauscht: durch die akzeptierten und abgelehnten Fälle abgedeckt.

**Offene Punkte für die Pipeline:**
- Die `pom.xml` hat keine `targetClasses`/`targetTests`-Konfiguration für PIT. Ob PIT 1.30.2 damit überhaupt mutiert, konnte ich nicht prüfen. Ich kann die Konfiguration ergänzen, wenn du das möchtest.
- Wenn du eine Beschreibung der Regeln hast, kann ich die Tests gegen sie prüfen und die `ist-verhalten`-Tags dort entfernen, wo die Beschreibung die Erwartung trägt.
- Im Code steht nichts dazu, ob nicht-ASCII-Ziffern wie `٣` als Ziffern zählen sollen. `Character.isDigit` akzeptiert sie. Das ist nur eine Beobachtung und ist nicht getestet.
