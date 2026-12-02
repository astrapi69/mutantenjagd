Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt ist noch nichts: Ob wirklich alle Mutanten getötet werden, zeigt erst der PIT-Bericht aus der Pipeline.

Ich bin die Mutanten der PIT-Standardmutatoren für `PasswordPolicy` einzeln durchgegangen. Jeder davon sollte mindestens einen Test zum Scheitern bringen:

| Stelle | Mutant | Welcher Test ihn tötet |
|---|---|---|
| Z. 6 `password == null` | Bedingung umgedreht | `rejectsNullPassword` (der Mutant stürzt mit einer NPE ab) und alle gültigen Fälle |
| Z. 6 `length() < 11` | Grenze `<= 11` / Bedingung umgedreht | genau 11 Zeichen werden akzeptiert, 10 Zeichen abgelehnt |
| Z. 11 `i < length()` / `i++` | Grenze `<=` / `i--` | jeder gültige Fall, weil der Zugriff auf den Index außerhalb des Strings eine Exception wirft |
| Z. 13 `isDigit` | Bedingung umgedreht | `rejectsPasswordWithoutDigit` |
| Z. 16 `isUpperCase` | Bedingung umgedreht | `rejectsPasswordWithoutUpperCase` |
| Z. 20 `!digit \|\| !upperCase` | beide Teile umgedreht | die beiden Tests darüber und die gültigen Fälle |
| Z. 23 `userName == null` | Bedingung umgedreht | `acceptsWithNullUserName` (NPE) und `rejectsPasswordContainingUserName` |
| Z. 23 `isEmpty()` | Bedingung umgedreht | `acceptsWithEmptyUserName` (ein leerer Teilstring ist immer enthalten) |
| Z. 24 `contains` | Bedingung umgedreht | `acceptsPasswordNotContainingUserName` bzw. die beiden Tests, in denen der Benutzername im Passwort steckt |
| Rückgabewerte | `true`/`false` vertauscht | jeweils ein Test mit positivem und einer mit negativem Ergebnis |

Einen gleichwertigen Mutanten, den kein Test erkennen kann, habe ich nicht gefunden. Wenn der Bericht doch Überlebende zeigt, ergänze ich in der nächsten Runde gezielt Tests dafür.
