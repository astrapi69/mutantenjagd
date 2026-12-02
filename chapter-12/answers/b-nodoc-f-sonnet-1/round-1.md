Ich habe `PasswordPolicyTest` mit 13 Tests angelegt. Ausgeführt habe ich nichts, ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht der Pipeline.

- **Beschreibung fehlt:** Das Projekt enthält nur `pom.xml` und `PasswordPolicy.java`, ohne Javadoc oder sonstige Spezifikation. Ich konnte also nicht prüfen, ob der Code von einer Beschreibung abweicht. Jede Erwartung ist aus dem Code abgelesen. Deshalb trägt jeder Test `@Tag("ist-verhalten")`, und die Klasse trägt ihn ebenfalls.
- **Was die Tests festhalten:**
  - `null` als Passwort wird abgelehnt.
  - Zehn Zeichen werden abgelehnt, elf akzeptiert.
  - Ohne Ziffer oder ohne Großbuchstaben wird abgelehnt.
  - Ziffer oder Großbuchstabe stehen am ersten oder letzten Zeichen.
  - Enthält das Passwort den Benutzernamen, wird es abgelehnt. Die Prüfung ignoriert die Groß- und Kleinschreibung bei beiden Werten.
  - Ein Benutzername, der `null` oder leer ist, wird ignoriert.
- **Fachlich zu klären:** Ob die Mindestlänge von 11 Zeichen und die Regel zum Benutzernamen so gewollt sind, kann ich nicht beurteilen. Falls es eine Beschreibung gibt, schick sie mir. Dann prüfe ich die Tests dagegen und melde Abweichungen.
