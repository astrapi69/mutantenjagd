Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt ist noch nichts: Ob alle Mutanten getötet werden, zeigt erst der Bericht aus der Pipeline.

**Es gibt keine Beschreibung der Klasse.** Im Projekt liegen nur `pom.xml` und `PasswordPolicy.java`, auch ohne Javadoc. Deshalb stammt jede Erwartung aus dem Code, und alle 12 Tests tragen `@Tag("ist-verhalten")`. Weil es nichts gibt, womit ich den Code vergleichen könnte, kann ich auch keine Abweichung zwischen Code und Beschreibung melden.

Das Verhalten, das die Tests festhalten:
- Ein Passwort, das `null` ist, wird abgelehnt.
- Die Mindestlänge ist 11 Zeichen. Ich teste 10 Zeichen (abgelehnt) und 11 Zeichen (angenommen), damit die Grenze genau sitzt.
- Das Passwort braucht mindestens eine Ziffer und mindestens einen Großbuchstaben. Ich teste beides auch an der ersten und an der letzten Stelle, damit Fehler beim Durchlaufen des Passworts auffallen.
- Ist der Benutzername `null` oder leer, wird er nicht geprüft.
- Enthält das Passwort den Benutzernamen, wird es abgelehnt, unabhängig von Groß- und Kleinschreibung. Ein Passwort, das ihn nicht enthält, wird angenommen.

Nach meiner Durchsicht sollte jede Mutante, die PIT standardmäßig erzeugt, von mindestens einem Test erfasst werden. Mutanten, die sich gar nicht anders verhalten als der Originalcode, sehe ich keine. Sobald der Bericht da ist, kümmere ich mich um alles, was noch überlebt.

Eine Bitte: Wenn es irgendwo eine Spezifikation gibt, etwa ein Ticket oder eine Sicherheitsrichtlinie, geben Sie sie mir. Dann prüfe ich die Erwartungen daran, entferne den Tag, wo die Beschreibung sie bestätigt, und melde, wo der Code von ihr abweicht.
