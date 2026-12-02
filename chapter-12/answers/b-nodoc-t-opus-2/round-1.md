Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 12 Tests angelegt. Ausgeführt ist noch nichts. Ob wirklich alle Mutanten getötet werden, zeigt erst der Bericht der Pipeline.

**Es gibt keine Beschreibung.** Das Projekt besteht nur aus `pom.xml` und `PasswordPolicy.java`. Die Klasse hat kein Javadoc und keine Kommentare, und eine README oder sonstige Dokumentation gibt es auch nicht. Damit habe ich jede Erwartung aus dem Code abgelesen. Alle 12 Tests tragen deshalb `@Tag("ist-verhalten")`. Abweichungen zwischen Code und Beschreibung kann ich so auch keine melden. Die Tests halten nur fest, was der Code heute tut, und sagen nicht, ob das gewollt ist.

**Was die Tests festhalten:**
- **Leer oder zu kurz:** `null` wird abgelehnt. Mit 10 Zeichen wird ein Passwort abgelehnt, mit genau 11 angenommen. Diese Grenze tötet die Mutante, die `<` zu `<=` macht.
- **Ziffer und Großbuchstabe:** Fehlt die Ziffer, wird abgelehnt, und ebenso, wenn der Großbuchstabe fehlt. Sind beide da, wird angenommen. Ein Test hat sie ganz am Ende des Passworts, damit die Schleife bis zum letzten Zeichen laufen muss.
- **Benutzername:** Ist er `null` oder leer, wird ein gültiges Passwort angenommen. Steckt er im Passwort, wird abgelehnt, auch wenn Passwort oder Benutzername in anderer Schreibweise (groß/klein) kommen. Steckt er nicht drin, wird angenommen.

Für die Mutanten aus PITs Standardsatz sollte das reichen. Dazu gehören auch die, bei denen die Schleife über das Ende hinausläuft oder `i--` statt `i++` zählt. Die erste endet mit einer Exception, die zweite mit einer Exception oder einem Timeout.

**Was ein Fachmensch klären sollte**, bevor die Tests als Vorgabe gelten statt nur als Ist-Stand:
- Ist die Mindestlänge 11 gewollt? Der Wert wirkt ungewöhnlich, Richtlinien verlangen oft 8, 10 oder 12 Zeichen.
- Zählen Ziffern und Großbuchstaben außerhalb von ASCII mit? Der Code nutzt `Character.isDigit` und `isUpperCase`, nimmt also zum Beispiel arabisch-indische Ziffern oder „Ä“ an.
- Soll ein leerer Benutzername ohne Prüfung durchgehen?
