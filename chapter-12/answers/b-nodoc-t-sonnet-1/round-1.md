Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht.

- **Keine Beschreibung gefunden:** `PasswordPolicy` hat kein Javadoc, und im Projekt liegt auch keine Markdown-Datei mit einer Beschreibung. Deshalb stammt jede Erwartung aus dem Code, und die ganze Testklasse trägt `@Tag("ist-verhalten")`.
- **Abweichungen:** Ich konnte keine melden, weil es nichts gibt, womit sich der Code vergleichen ließe. Ob die Grenze von 11 Zeichen oder die Regel zum Benutzernamen so gewollt sind, kann ich nicht beurteilen. Die Tests halten nur fest, was der Code heute tut.
- **Abgedeckt:**
  - Länge: 10 Zeichen werden abgelehnt, 11 angenommen. `null` und der leere String werden abgelehnt.
  - Ziffer und Großbuchstabe: Es gibt je einen Test ohne Ziffer, ohne Großbuchstaben und ohne beides. Außerdem steht die Ziffer und der Großbuchstabe je einmal am Anfang und einmal am Ende des Passworts.
  - Benutzername: Die Prüfung ignoriert Groß- und Kleinschreibung, und zwar getrennt für Passwort und Benutzername. Dazu kommen Tests für einen Benutzernamen, der nicht im Passwort steht, sowie für `null` und leer. Ein ungültiges Passwort wird auch bei `null` oder leerem Benutzernamen abgelehnt.

Den PIT-Bericht kann ich in der nächsten Runde auswerten und überlebende Mutanten gezielt angehen.
