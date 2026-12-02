Ich ändere in dieser Runde nichts mehr. Der Bericht zeigt, dass die Vorgaben allein das Ziel blockieren.

**Was der Bericht zeigt**
- `rejectsPasswordWithElevenCharacters` ist rot, wie erwartet. Die Beschreibung verlangt zwölf Zeichen, der Code akzeptiert elf.
- PIT bricht deshalb ab, bevor es mutiert: „Mutation testing requires a green suite“. Es gibt keinen Mutationsbericht. Die Liste der nicht erkannten Mutanten ist leer, weil kein XML entstanden ist. Das ist keine Aussage über die Güte der Tests.

**Warum ich nicht weitermachen kann, ohne eine Regel zu brechen**
- Den Test grün zu bekommen, hieße, die Erwartung an den Code anzupassen. Das verbietet die erste Regel.
- Die Mutantenjagd braucht also einen grünen Baseline-Lauf. Das ist mit der Regel „Abweichung bleibt rot“ nicht vereinbar.
- Weitere Tests würden daran nichts ändern: Solange ein Test rot ist, misst PIT nichts.

**Drei Wege, die du entscheidest**
1. **Code korrigieren** auf `password.length() < 12`. Das liegt außerhalb von `src/test/java`, deshalb mache ich es nicht selbst. Danach wird der Test grün, PIT läuft, und ich kann die überlebenden Mutanten gezielt angehen. Der Mutant `< 11` → `<= 11` verschwindet dann mit der Änderung.
2. **Abweichungstest aus dem Lauf ausnehmen**, etwa per Tag `abweichung` und `excludedGroups` bzw. `excludedTests` in Surefire und PIT. Das braucht eine Änderung der `pom.xml`, die ich ebenfalls nicht machen darf. Der Test bleibt dann rot sichtbar, aber PIT läuft auf dem Rest.
3. **Lassen wie es ist.** Dann liefert die Pipeline auch in Zukunft keinen Mutationsbericht.

Ich empfehle Weg 1. Die Beschreibung sagt eindeutig zwölf, der Code ist ein Fehler. Sag mir, welchen Weg du willst. Mit Weg 1 oder 2 gehe ich direkt in die nächste Runde.
