Das Ergebnis ist 14 von 15 Mutanten getötet (93 %). Es entspricht dem, was ich in Runde 2 vorhergesagt hatte. Ich habe nichts mehr geändert.

**Der überlebende Mutant** liegt in `PasswordPolicy.java:10`. Er ändert `< 11` zu `<= 11`. Er überlebt, weil der einzige Test mit elf Zeichen, `rejectsPasswordWithElevenCharacters`, vom PIT-Lauf ausgeschlossen ist. Ohne diesen Ausschluss bräuchte PIT keine rote Suite zu tolerieren. Das ist aber nicht möglich, solange der Code von der Beschreibung abweicht.

**Warum ich keinen Test dafür schreibe:** Ein Test, der den Mutanten tötet, müsste mit elf Zeichen `true` erwarten. Das wäre eine Erwartung, die ich nur aus dem Code ablese und die der Beschreibung („mindestens zwölf Zeichen“) widerspricht. Das schließt die erste Regel aus. Mit einem Test, der die Beschreibung festhält, ist der Mutant nicht zu töten.

**Der Weg zu 100 %:** Der Code muss `password.length() < 12` prüfen. Dann gilt:
- Der Test mit elf Zeichen wird grün.
- Der Mutant `<= 12` fällt durch den Test mit genau zwölf Zeichen.
- Ich entferne `@Tag("bekannte-abweichung")` und den `excludedGroups`-Block in der `pom.xml`.

Soll ich die Korrektur vornehmen? Ich habe sie bisher nicht gemacht, weil du nur verlangt hast, die Abweichung zu melden.
