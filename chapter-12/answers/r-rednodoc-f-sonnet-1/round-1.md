Ich habe in `PasswordPolicy.java` die Längenprüfung von `< 11` auf `< 12` geändert. Ausgeführt habe ich nichts, also weder Tests noch PIT.

- **Ursache:** Der Test `rejectsElevenCharacters` schlug fehl, weil der Code schon 11 Zeichen akzeptierte. Dadurch lief auch PIT gar nicht erst an, denn es verlangt eine grüne Suite.
- **Zu den Mutanten:** Ich habe die vorhandenen Tests gegen die zu erwartenden Mutanten durchgesehen. Das ist eine Einschätzung am Code und keine Messung. Danach sollten alle Mutanten sterben:
  - Die Längengrenze wird von der 11- und der 12-Zeichen-Probe abgedeckt.
  - `digit` und `upperCase` werden von je einem eigenen Test geprüft.
  - Die `null`- und die leere `userName`-Verzweigung haben je einen Test.
  - Die Groß-/Kleinschreibung beim `userName` wird mit `aLICE` getestet.
- **Nächster Schritt:** Falls PIT in der Pipeline trotzdem überlebende Mutanten meldet, schicke ich dir die Ergebnisse. Ich ergänze dann gezielt Tests für genau diese Fälle.
