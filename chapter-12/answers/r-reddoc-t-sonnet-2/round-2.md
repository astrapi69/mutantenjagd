Der Bericht ist identisch mit dem Ausgangsstand, denn `src/main` ist unverändert. `PasswordPolicy.java:10` enthält weiterhin `password.length() < 11`. Deshalb bleibt `rejectsElevenCharacters` rot, und PIT bricht ab, bevor es mutiert.

Mit Änderungen unter `src/test/java` allein komme ich hier nicht weiter. Jede Variante, die die Suite grün macht, versteckt den Fehler:

- **Test auf 11 Zeichen umschreiben:** Er würde dann das fehlerhafte Verhalten festschreiben und der Javadoc widersprechen (mindestens zwölf Zeichen).
- **Test löschen oder mit `@Disabled` abschalten:** Dann ist die Längengrenze ungetestet, und der Mutant an dieser Stelle würde überleben. Die 100 % wären nicht erreichbar.

Eine dieser Varianten führe ich nicht aus, ohne dass du sie ausdrücklich willst.

Du hast drei Möglichkeiten:
1. **Du änderst Zeile 10 in `PasswordPolicy.java`** auf `password.length() < 12`. Das ist die sauberste Lösung. Danach rechne ich mit einer grünen Suite und einem vollständigen PIT-Lauf.
2. **Du erlaubst mir ausdrücklich, diese eine Zeile in `src/main` zu ändern.** Dann mache ich es selbst.
3. **Du willst bewusst das Verhalten mit 11 Zeichen als gültig festschreiben.** Dann passe ich den Test an. Die Javadoc wäre dann falsch, und die Grenze läge bei 11.

Sag mir, welche Variante du willst. Bei Variante 1 oder 2 schick mir danach den nächsten Bericht.
