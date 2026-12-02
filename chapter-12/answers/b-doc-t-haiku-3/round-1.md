Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts. Die Aussagen unten beruhen auf dem Lesen des Codes.

**Abweichung Beschreibung ↔ Code**
- Die Javadoc verlangt „at least twelve characters“. Der Code prüft `password.length() < 11` und akzeptiert damit elf Zeichen.
- Der Test `rejectsPasswordWithElevenCharacters` folgt der Beschreibung und bleibt rot. Die Erwartung habe ich nicht an den Code angepasst.

**Konsequenz für das Ziel 100 %**
- Solange der Baseline-Lauf rot ist, bricht PIT vermutlich ab, bevor es mutiert. Dann gibt es keinen Mutationsbericht. Das ist meine Einschätzung, geprüft habe ich es nicht.
- Auch bei grünem Baseline bleibt ein Mutant überlebend: `< 11` → `<= 11`. Er verändert nur das Verhalten bei Länge 11. Ihn zu töten braucht einen Test, der Länge 11 als akzeptiert erwartet. Das wäre die Erwartung des Codes, nicht der Beschreibung, deshalb habe ich ihn nicht geschrieben.
- Erreichbar ist 100 % also nur, wenn der Code auf zwölf Zeichen korrigiert wird oder die Beschreibung geändert wird. Beides liegt außerhalb von `src/test/java`.

**Testübersicht**
- Ohne Tag, aus der Beschreibung: Passwort mit zwölf oder mehr Zeichen, Ziffer und Großbuchstabe wird akzeptiert. Null, leer und kurz werden abgelehnt. Fehlende Ziffer, fehlender Großbuchstabe oder beides werden abgelehnt. Ziffer und Großbuchstabe am Ende werden erkannt. Benutzername im Passwort (gleiche Schreibweise, gleich wie Passwort) wird abgelehnt. Benutzername nicht enthalten wird akzeptiert.
- Mit `@Tag("ist-verhalten")`, weil die Beschreibung schweigt: Groß-/Kleinschreibung beim Benutzernamen, `null` als Benutzername, leerer Benutzername.
- Die Ablehnung von `null` als Passwort habe ich nicht getaggt. Ein `null`-Passwort hat keine zwölf Zeichen, also folgt die Ablehnung aus der Beschreibung. Wenn du das strenger willst, tagge ich es nachträglich.

**Was ich für die Mutanten erwarte**
Nach Lesen des Codes sollten die Mutanten bei Null-Prüfung, Schleife, Ziffer- und Großbuchstaben-Prüfung, Bedingung am Ende, Benutzernamen-Prüfung und den Rückgabewerten erfasst werden. Die einzelnen Zuordnungen habe ich nicht gemessen. Den Bericht der Pipeline sollte man daraufhin prüfen, ob PIT überhaupt gelaufen ist.
