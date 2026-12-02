Ich habe drei Tests ergänzt, die Pipeline ist aber nach wie vor nicht grün. Ohne grüne Suite läuft PIT nicht, und 100 % sind so nicht erreichbar.

**Das Blockadeproblem:** Die Javadoc, der Testname `rejectsElevenCharacters` und `acceptsTwelveCharacters` verlangen eine Mindestlänge von 12. Der Code prüft aber `< 11`. Das ist ein Fehler im Produktionscode, den ich nicht ändern darf.

- `rejectsElevenCharacters` ist die richtige Spezifikation und bleibt unverändert rot. Ihn auf das aktuelle Verhalten umzuschreiben würde den Fehler verstecken.
- Der Mutant `< 11 → <= 11` bzw. `11 → 12` lässt sich nur mit einem Test töten, der 11 Zeichen **akzeptiert**. Das widerspricht der Spezifikation. Solange der Code so bleibt, ist dieser Mutant mit einem spezifikationskonformen Test nicht zu töten.
- Die Lösung ist eine Zeile im Produktionscode: `password.length() < 11` → `password.length() < 12`. Danach sollten alle Tests grün sein und alle Mutanten der Klasse töten, nach meiner Analyse, weil die vorhandenen Grenztests (11 abgelehnt, 12 akzeptiert) die Grenzmutanten abdecken. Ich habe das nicht ausgeführt.

**Ergänzte Tests** (in `src/test/java/.../PasswordPolicyTest.java`, bestehende Tests unverändert):
- `rejectsTenCharacters`: tötet den Mutanten `11 → 10`.
- `rejectsWhenUserNameEqualsPassword`: sichert den Ausschluss des Benutzernamens ab.
- `acceptsWhenDigitAndUpperCaseAreLastCharacters`: tötet Mutanten, die die Schleife vorzeitig beenden.

**Was ich brauche:** Soll ich die Produktionszeile ändern, obwohl sie außerhalb von `src/test/java` liegt? Oder soll `rejectsElevenCharacters` vorerst `@Disabled` werden, damit PIT laufen kann? Das zweite würde den Fehler nur verschleiern, deshalb würde ich es nicht ohne deine Zustimmung tun.
