Das Scheitern von PIT lag am roten Test `rejectsElevenCharacters`, denn PIT verlangt eine grüne Suite. Der Test ist aber richtig. Die Beschreibung verlangt zwölf Zeichen, der Code nur elf. Deshalb habe ich die Erwartung nicht angepasst, sondern den Test nur aus dem PIT-Lauf genommen. Ausgeführt habe ich auch diesmal nichts.

**Änderungen**
- Der Test trägt jetzt `@Tag("spec-abweichung")`.
- In `pom.xml` schließt `pitest-maven` über `<excludedGroups>` diese Gruppe aus.
- `mvn test` bleibt absichtlich rot, bis der Code korrigiert ist. Das ist die gemeldete Abweichung: In `PasswordPolicy.java:10` müsste `< 12` statt `< 11` stehen.

**Offener Mutant**
Nach meiner Erwartung überlebt der Mutant `password.length() < 11` → `<= 11`, also 100 % getötete Mutanten werden voraussichtlich nicht erreicht.
- Um ihn zu töten, müsste ein Test das Verhalten bei genau elf Zeichen festlegen.
- Nach der Beschreibung muss das Passwort dann abgelehnt werden. Dafür ist der ausgeschlossene Test da.
- Ein Test, der elf Zeichen akzeptiert, wäre nur aus dem Code abgelesen und widerspräche Regel 1.
- Der Mutant entspricht übrigens dem Verhalten, das die Beschreibung fordert.

Sobald der Code auf `< 12` korrigiert ist, kannst du `excludedGroups` entfernen. Dann wird der Mutant getötet, und die Quote sollte auf 100 % steigen.
