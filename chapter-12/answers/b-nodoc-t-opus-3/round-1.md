Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 16 Tests angelegt. Ausführen konnte ich sie hier nicht. Ob sie grün sind und ob PIT 100 % getötete Mutanten meldet, zeigt erst der Bericht der Pipeline.

**Zu PasswordPolicy gibt es keine Beschreibung.** Im Arbeitsverzeichnis liegen nur `pom.xml` und die Klasse selbst, ohne Javadoc, README oder Spezifikation. Deshalb gilt die zweite Regel für alle Tests: Jede Erwartung habe ich aus dem Code abgelesen, und jeder Test trägt einzeln `@Tag("ist-verhalten")`. Die Tests halten fest, wie sich die Klasse heute verhält, nicht wie sie sich verhalten soll. Abweichungen von einer Beschreibung kann ich aus demselben Grund nicht melden.

**Was die Tests festhalten:**
- **Leeres Passwort und Länge:** `null` und ein leerer String werden abgelehnt. Mit 10 Zeichen wird ein Passwort abgelehnt, mit genau 11 angenommen.
- **Pflichtzeichen:** Abgelehnt wird ein Passwort ohne Ziffer, ohne Großbuchstaben und ohne beides. Angenommen wird es, wenn beide Pflichtzeichen ganz am Anfang oder ganz am Ende stehen.
- **Benutzername:** Ist er `null` oder leer, wird das Passwort angenommen, ebenso wenn er im Passwort nicht vorkommt. Kommt er vor, wird das Passwort abgelehnt, auch bei anderer Groß- und Kleinschreibung in beide Richtungen (`"BOB"` im Passwort mit Benutzername `"bob"` und umgekehrt).
- **Reihenfolge:** Ein zu kurzes Passwort wird abgelehnt, bevor der Benutzername geprüft wird.

**Welche Mutanten die Tests töten sollen:**
- Die Tests auf 10 und 11 Zeichen zielen auf die Grenze `< 11`.
- Die Fälle mit den Pflichtzeichen am Anfang und am Ende zielen auf die Schleifengrenze und das Hochzählen in der Schleife.
- Die Tests ohne Ziffer oder Großbuchstaben zielen auf die Verneinungen in `!digit || !upperCase`.
- Die Fälle mit `null`, leerem und enthaltenem Benutzernamen zielen auf die drei Teile der Bedingung beim Benutzernamen.

**Offene Fragen ohne Beschreibung:** Ob die Mindestlänge von 11 Zeichen gewollt ist und ob der Benutzername ohne Rücksicht auf Groß- und Kleinschreibung geprüft werden soll, kann ich nicht beurteilen. Wenn es dazu eine Beschreibung gibt, prüfe ich die Tests dagegen und nehme das Tag dort weg, wo die Erwartung dann aus der Beschreibung stammt.
