Runde 2 ist wie erwartet ausgegangen: 14 von 15 Mutanten sind getötet, einer überlebt. Ich habe in dieser Runde nichts geändert.

**Überlebender Mutant:** `PasswordPolicy.java:10`, `changed conditional boundary` (`< 11` zu `<= 11`). Er unterscheidet sich vom Original nur bei Passwörtern mit genau elf Zeichen.

**Warum ich ihn nicht töte:**
- Ein Test, der für elf Zeichen `true` erwartet, würde den Fehler im Code festschreiben. Das widerspricht der Beschreibung (mindestens zwölf Zeichen).
- Der Test `rejectsPasswordWithElevenCharacters` würde den Mutanten töten. PIT läuft aber nur grün, wenn dieser Test ausgenommen ist, weil er auf dem unveränderten Code rot ist.

**Abweichung, die du entscheiden musst:** Der Code lässt elf Zeichen durch, die Beschreibung verlangt zwölf. Das ist ein Fehler im Produktivcode. Ich habe ihn nicht stillschweigend korrigiert, weil du die Abweichung gemeldet haben wolltest.

**Vorschlag:** Ändere `< 11` auf `< 12` in `PasswordPolicy.java:10`. Danach wird der Test grün und der Mutant getötet. Die Ausnahme `excludedGroups` in der `pom.xml` kann dann wieder raus. Das wären 15 von 15 Mutanten (100 %).

Sag Bescheid, dann mache ich beides. Wenn der Code bewusst bei elf Zeichen bleiben soll, ist die Beschreibung falsch. Dann müsste sie geändert werden, und die Tests richten sich nach der neuen Beschreibung.
