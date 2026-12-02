Das Ergebnis stimmt mit meiner Erwartung aus Runde 2 überein: 14 von 15 Mutanten sind getötet (93 %). Der eine überlebende Mutant ist `changed conditional boundary` in Zeile 10, also `< 11` → `<= 11`. Ich ändere nichts mehr, und der Grund steht unten.

**Warum der Mutant überlebt**
- Er verhält sich so, wie die Beschreibung es verlangt: Bei `<= 11` werden elf Zeichen abgelehnt.
- Getötet würde er nur von einem Test, der elf Zeichen akzeptiert. Diese Erwartung käme allein aus dem Code und widerspräche der Beschreibung (zwölf Zeichen). Das verbietet Regel 1.
- Die richtige Erwartung steckt schon in `rejectsElevenCharacters`. Dieser Test ist rot und von PIT ausgenommen.

Die 100 % lassen sich deshalb nur erreichen, wenn der Code geändert wird. Das habe ich nicht getan, weil du nur Tests verlangt hast.

**Nächster Schritt**
1. In `PasswordPolicy.java:10` `password.length() < 11` durch `password.length() < 12` ersetzen.
2. In `pom.xml` den Block `<excludedGroups>` mit der Gruppe `spec-abweichung` entfernen.
3. Das `@Tag("spec-abweichung")` am Test kann bleiben oder weg.

Danach ist `rejectsElevenCharacters` grün. Der Mutant `<= 11` verhält sich dann nicht mehr wie der Originalcode, und der Test tötet ihn. Das sollte 15 von 15 ergeben, aber ich kann es nicht ausführen. Soll ich die Codekorrektur und die pom-Änderung übernehmen?
