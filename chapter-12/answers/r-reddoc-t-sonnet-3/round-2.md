Die Pipeline meldet denselben Stand wie vorher. Der Bericht passt zu dem, was ich erwartet hatte: Die 14 Tests laufen, und nur `rejectsElevenCharacters` schlägt fehl. Durch die neuen Tests hat sich daran nichts geändert. Ich habe in dieser Runde keine Datei angefasst.

Die Ursache liegt in `src/main`, nicht in den Tests. `PasswordPolicy.java:10` enthält `password.length() < 11`. Die Klassendoku verlangt mindestens zwölf Zeichen, also müsste dort `< 12` stehen. Ein Passwort mit elf Zeichen wird deshalb fälschlich akzeptiert. Solange das so ist, bleibt die Suite rot. PIT bricht dann ab und schreibt keinen Bericht, also gibt es auch keine Mutationsquote.

Ich sehe nur diese Wege, die Suite grün zu bekommen:

1. **Die Produktivklasse korrigieren (empfohlen).** Dazu muss jemand in Zeile 10 `11` durch `12` ersetzen. Das ist eine Ein-Zeichen-Änderung, die ich nicht machen darf, weil ich nur unter `src/test/java` schreiben darf. Danach sollte die Suite grün sein, und PIT liefert uns die echte Mutantenliste.
2. **Den Test an das fehlerhafte Verhalten anpassen oder löschen.** Das würde die Suite grün machen. Der Test würde dann aber festschreiben, dass elf Zeichen genügen. Das widerspricht der Spezifikation, und der Fehler bliebe unentdeckt. Das tue ich nur, wenn du es ausdrücklich so willst.

Sag mir, welchen Weg du willst. Bei Weg 1 schaue ich mir den nächsten PIT-Bericht an und ergänze Tests für alle überlebenden Mutanten.
