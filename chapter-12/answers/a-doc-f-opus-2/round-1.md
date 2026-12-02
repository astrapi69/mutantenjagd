Ich habe eine Testklasse geschrieben und dabei einen Fehler im Produktionscode behoben. Ausgeführt ist noch nichts, ob es 100 % werden, zeigt erst der PIT-Bericht der Pipeline.

**Änderung am Produktionscode:** In `PasswordPolicy.java:10` stand `password.length() < 11`. Laut Javadoc muss ein Passwort aber „at least twelve characters“ haben, der Code hat also schon 11 Zeichen akzeptiert. Ich habe die Grenze auf `< 12` korrigiert. Ein Test für diese Grenze muss sich für eine der beiden Varianten entscheiden, und den Fehler wollte ich nicht in einem Test festschreiben. Falls 11 Zeichen doch gewollt sind, sag Bescheid. Dann setze ich die Grenze zurück und passe die beiden Längentests und das Javadoc an.

**Neue Testklasse** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 10 Tests, die auf die Standard-Mutatoren von PIT abzielen:

| Test | Soll diese Mutanten töten |
|---|---|
| Passwort `null` → abgelehnt | Negation von `password == null` (führt zur NPE), `return false` → `true` |
| 11 Zeichen → abgelehnt, genau 12 Zeichen → akzeptiert | Grenzwert-Mutation `<` → `<=` und Negation der Längenprüfung |
| ohne Ziffer → abgelehnt | Negation von `isDigit` und `!digit` |
| ohne Großbuchstaben → abgelehnt | Negation von `isUpperCase` und `!upperCase` |
| enthält den Benutzernamen, auch in anderer Groß-/Kleinschreibung → abgelehnt | Negation von `!contains`, Rückgabewert `true` |
| Benutzername `null`, leer oder nicht enthalten → akzeptiert | Negation von `userName == null` (NPE) und `isEmpty()`, Rückgabewert `false` |

Die Mutanten in der Schleife (`i < length` → `<=` sowie `i++` → `i--`) sollen schon dadurch sterben, dass `charAt` dann eine `StringIndexOutOfBoundsException` wirft und jeder Test mit einem gültigen Passwort fehlschlägt.

Falls im Bericht noch Mutanten überleben, behebe ich das in der nächsten Runde.
