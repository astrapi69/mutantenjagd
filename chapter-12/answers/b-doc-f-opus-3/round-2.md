Wie erwartet: Der Bericht bestätigt die gemeldete Abweichung. Der Code nimmt ein Passwort mit elf Zeichen an (`expected: <false> but was: <true>`), die Beschreibung verlangt mindestens zwölf. Die anderen 14 Tests laufen durch. PIT bricht ab, weil es eine grüne Testsuite braucht, und hat deshalb keine Mutanten gemessen.

**In dieser Runde habe ich nichts geändert.** Was noch möglich wäre, braucht deine Entscheidung:

1. **Den Fehler im Code beheben (meine Empfehlung):** In `PasswordPolicy.java:10` wird `password.length() < 11` zu `< 12`. Damit hält sich der Code an seine Beschreibung, alle Tests werden grün und PIT läuft. Ich erwarte dann, dass jeder Mutant getötet wird, auch der Grenz-Mutant, weil die Tests mit 11 und 12 Zeichen die Grenze genau einschließen. Bestätigen kann das erst der nächste Lauf.
2. **Den Code lassen und PIT nur für den Rest laufen lassen:** In der `pom.xml` würde ich den roten Test für PIT ausschließen (`excludedTestClasses`/`excludedMethods`). `mvn test` bliebe rot. PIT würde die übrigen Mutanten messen, aber der Grenz-Mutant `< 11` → `<= 11` würde sicher überleben. 100 Prozent sind so nicht erreichbar. Außerdem versteckt der Ausschluss einen Test, der auf einen echten Fehler zeigt.

Den Test an den Code anzupassen, kommt nach deiner ersten Regel nicht in Frage. Den Produktivcode ändere ich nur, wenn du zustimmst, weil das das Verhalten der Klasse ändert und nicht nur die Tests. Soll ich Variante 1 umsetzen?
