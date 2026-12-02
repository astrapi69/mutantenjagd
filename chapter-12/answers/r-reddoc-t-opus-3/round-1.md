Ich habe **keine Datei geändert**. Der rote Test deckt einen echten Fehler im Produktionscode auf, und den kann ich nur über die Tests nicht beheben, ohne die Spezifikation zu verfälschen.

## Ursache

In `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java:10` steht:

```java
if (password == null || password.length() < 11) {
```

Laut Javadoc (Zeile 4) braucht ein Passwort aber **mindestens zwölf Zeichen**. Ein Passwort mit 11 Zeichen wird also fälschlich angenommen. Genau das meldet `rejectsElevenCharacters`, und zwar zu Recht. Die Prüfung müsste `< 12` lauten.

## Warum ich den Test nicht angepasst habe

Unter src/test/java ginge die Pipeline nur auf grün, wenn ich den Test umdrehe (11 Zeichen werden angenommen), lösche oder deaktiviere. Damit würde die Suite den Fehler festschreiben statt ihn zu melden. PIT würde dann zwar laufen, aber die 100 % würden falsches Verhalten absichern. Solange ein Test rot ist, startet PIT überhaupt nicht. Zusätzliche Tests bringen im Moment also auch nichts.

## Was nach der Korrektur zu erwarten ist

Ich habe die bestehenden 8 Tests von Hand gegen die Standard-Mutatoren von PIT geprüft, ausgehend vom korrigierten Code (`< 12`). Gemessen ist das nicht. Nach meiner Prüfung sollte jeder Mutant erkannt werden:

- **Grenze `<= 12`:** wird von `acceptsTwelveCharacters` erkannt.
- **Verneinte Null-Prüfung, Längenprüfung, `return false` → `true`:** werden von `rejectsNull` und `acceptsTwelveCharacters` erkannt.
- **Schleife (`<=`, `i--`):** die Exception oder der Timeout erkennt den Mutanten.
- **Verneintes `isDigit`/`isUpperCase` und die Mutanten in Zeile 24:** werden von `rejectsWithoutDigit`, `rejectsWithoutUpperCase` und `acceptsTwelveCharacters` erkannt.
- **Zeile 27/28 (`userName == null`, `isEmpty`, `contains`):** werden von den Tests mit Benutzername `null`, `""`, enthaltenem und nicht enthaltenem Namen erkannt.

## Nächster Schritt

Bitte entscheide eine dieser Möglichkeiten:

1. **Du korrigierst Zeile 10 auf `< 12`** oder erlaubst mir, das zu tun. Dann sollte die Suite grün sein, und ich rechne mit 100 % erkannten Mutanten. Falls PIT doch einen überlebenden Mutanten meldet, ergänze ich in der nächsten Runde gezielt Tests.
2. **Die Grenze von 11 ist tatsächlich gewollt.** Dann ist das Javadoc falsch, und ich passe den Test an die neue Regel an.
