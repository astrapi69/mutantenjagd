Ich habe keine Datei geändert. Die Ursache liegt in `PasswordPolicy`, und die darf ich nicht anfassen.

`PasswordPolicy.java:10` prüft `password.length() < 11`. Javadoc und Test `rejectsElevenCharacters` verlangen mindestens 12 Zeichen, richtig wäre also `< 12`. Der Test ist korrekt und schlägt zu Recht fehl. Weil er rot ist, bricht PIT mit „Mutation testing requires a green suite“ ab, und es gibt keinen Mutationsbericht.

Ich sehe drei Wege:
1. **Produktivcode korrigieren** (`< 12`). Das ist die richtige Lösung, liegt aber außerhalb von `src/test/java`. Danach sollten nach meiner Durchsicht der Mutanten alle bestehenden Tests ausreichen. Einen Bericht habe ich nicht, das ist nur meine Einschätzung.
2. **Den Test an den Fehler anpassen**, sodass 11 Zeichen akzeptiert werden. Das würde den Bug als gewünschtes Verhalten festschreiben, deshalb mache ich es nicht.
3. **Den Test mit `@Disabled` abschalten.** Das würde PIT grün stellen, aber den Fehler verdecken, und der Grenzwert-Mutant bliebe unentdeckt. Auch das mache ich nicht.

Sag mir, ob du den Produktivcode korrigierst oder ob ich einen der beiden anderen Wege gehen soll. Wenn du ihn korrigierst, schicke ich dir im nächsten Durchlauf den PIT-Bericht.
