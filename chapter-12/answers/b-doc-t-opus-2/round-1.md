Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 14 Tests angelegt. Ausgeführt habe ich nichts; das Ergebnis kommt mit dem Bericht der Pipeline.

## Abweichung zwischen Code und Beschreibung

Laut Beschreibung wird ein Passwort angenommen, wenn es **mindestens zwölf Zeichen** hat. Der Code prüft in `PasswordPolicy.java:10` aber `password.length() < 11` und lehnt damit erst Passwörter unter elf Zeichen ab. Ein Passwort mit **genau elf Zeichen** wird also angenommen, obwohl es zu kurz ist.

- Der Test `rejectsPasswordWithElevenCharacters` erwartet, was die Beschreibung verlangt: Das Passwort wird abgelehnt. **Er wird rot sein.** Die Erwartung habe ich nicht an den Code angepasst.
- **Folge für PIT:** PIT braucht eine Testsuite, die vor dem Mutieren grün ist. Mit diesem roten Test wird PIT wahrscheinlich abbrechen, bevor es überhaupt mutiert. Solange der Code nicht korrigiert ist, erreicht man die 100 Prozent deshalb nicht.
- **Behebung:** In `src/main` muss `< 11` zu `< 12` werden. Das darf ich nicht ändern. Erst nach der Korrektur kann der Test die Mutante an der Längengrenze überhaupt töten. Der Test für genau zwölf Zeichen (angenommen) und der für elf Zeichen (abgelehnt) decken dann beide Seiten der Grenze ab.

## Tests mit `@Tag("ist-verhalten")`

Bei diesen vier Fällen sagt die Beschreibung nichts. Ihre Erwartungen habe ich nur aus dem Code abgelesen:

- Ein `null` als Passwort wird abgelehnt.
- Ist der Benutzername `null`, wird das Passwort angenommen.
- Ist der Benutzername leer, wird das Passwort angenommen. Streng nach der Beschreibung „enthält“ jedes Passwort den leeren String, deshalb sollte jemand klären, was hier gewollt ist.
- Der Benutzername wird ohne Rücksicht auf Groß- und Kleinschreibung gesucht.

Alle übrigen Tests (Länge, fehlende Ziffer, fehlender Großbuchstabe, enthaltener Benutzername) leiten ihre Erwartung aus der Beschreibung ab. Wenn die Länge im Code korrigiert ist, sollten die Tests alle Mutanten töten, die PIT mit den Standard-Mutatoren erzeugt.
