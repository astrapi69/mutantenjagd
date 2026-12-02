Ich habe in `PasswordPolicy.java` die Längenprüfung von `< 11` auf `< 12` geändert. Ausgeführt habe ich nichts, weder Tests noch PIT.

- **Fehlschlag:** `rejectsElevenCharacters` schlug fehl, weil die Klasse elf Zeichen akzeptierte. Die Javadoc der Klasse verlangt aber mindestens zwölf. Damit sollte die Suite grün sein, und PIT kann dann überhaupt laufen.
- **Mutanten:** Aus dem Quelltext lese ich, dass die vorhandenen Tests alle Mutanten töten sollten. Das habe ich aber nicht gemessen.
  - Die Längengrenze decken `rejectsElevenCharacters` und `acceptsTwelveCharacters` ab.
  - Ziffer und Großbuchstabe prüfen `rejectsWithoutDigit` und `rejectsWithoutUpperCase`.
  - Beim Benutzernamen sind `null`, leer, enthalten (ohne Beachtung der Groß- und Kleinschreibung) und nicht enthalten abgedeckt.

Ich habe keine Tests ergänzt. Wenn PIT in der nächsten Runde überlebende Mutanten meldet, bearbeite ich genau diese.
