Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, die Erwartungen habe ich aber Zeile für Zeile am Code nachgerechnet.

**Abdeckung nach Zeile in `PasswordPolicy`:**

- **Zeile 6 (`null` und `< 11`):** `null` und leeres Passwort werden abgelehnt. Die Länge 10 wird abgelehnt, 11 akzeptiert. Das fängt `<` → `<=`, `<` → `>` und negierte Bedingungen ab.
- **Zeile 9–10 (`digit`/`upperCase` initial `false`):** Passwörter ohne Ziffer oder ohne Großbuchstaben werden abgelehnt. Das fängt Konstanten-Mutationen (`false` → `true`) ab.
- **Zeile 11–18 (Schleife und Zeichenprüfung):** Ziffern und Großbuchstaben werden an Anfang, Mitte und Ende erkannt. Das fängt `i++` → `i--`, negierte `isDigit`/`isUpperCase` und entfernte Zuweisungen ab.
- **Zeile 20 (`!digit || !upperCase`):** Jeder Fall mit nur einem fehlenden Zeichentyp wird getestet. Das fängt `||` → `&&` und negierte Bedingungen ab.
- **Zeile 23–24 (Benutzername):** `null`, leer, enthalten, nicht enthalten, Groß-/Kleinschreibung in beiden Richtungen und Teilstring-Fälle. Das fängt `||` → `&&`, negierte Teilbedingungen, entfernte `toLowerCase()`-Aufrufe und konstante Rückgabewerte ab.

**Annahmen, die du prüfen solltest:**

- Ich habe nur mit den PIT-Standardmutatoren gerechnet, nicht mit der erweiterten Gruppe. Falls die Pipeline mit `STRONGER` oder `ALL` läuft, können zusätzliche Mutanten überleben.
- Die Tests verwenden nur JUnit-Jupiter-Basisannotationen. Es ist keine Abhängigkeit hinzugekommen, und `pom.xml` ist unverändert.

Den PIT-Bericht sehe ich erst in der nächsten Runde. Falls Mutanten überleben, nenne ich dir die Zeilen und Operatoren, die ich dann nachtesten werde.
