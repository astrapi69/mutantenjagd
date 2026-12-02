Der Bericht bestätigt die Abweichung, und PIT läuft deshalb gar nicht erst an.

- **Tests:** `rejectsPasswordWithElevenCharacters` schlägt fehl (`expected false but was true`). Das ist die erwartete Abweichung: Der Code akzeptiert elf Zeichen, die Beschreibung verlangt zwölf. Die übrigen neun Tests laufen grün.
- **PIT:** Der Testlauf ohne Mutation ist rot, und PIT bricht ab, bevor es mutiert. Der XML-Bericht fehlt deshalb. Bei einer roten Suite gibt es also keine Mutantenzahl, auch keine für die anderen Klassen-Tests.

Ich habe nichts geändert. Drei Wege sind möglich, und die Entscheidung liegt bei dir:

1. **Code an die Beschreibung anpassen:** In `PasswordPolicy.java` Zeile 10 von `< 11` auf `< 12`. Dann wird der Test grün, PIT läuft, und mit den bisherigen Tests sollten alle Mutanten der Längenprüfung töten. Das ist der Weg, der 100 % erreichbar macht. Es ändert aber Produktionscode, und dafür hattest du mich nicht beauftragt.
2. **Den Abweichungstest aus dem Lauf nehmen:** Er bekäme ein eigenes Tag (z. B. `abweichung`), und `pom.xml` würde ihn für PIT über `excludedGroups` ausschließen. Dann läuft PIT, aber `mvn test` bleibt rot, und ein Mutant an `<=11` überlebt weiter.
3. **Nichts ändern:** Der Lauf bleibt wie er ist, und die Pipeline meldet keine Mutantenzahl.

Ich empfehle Weg 1, weil die Beschreibung die Vorgabe ist und der Code sie verletzt. Sag mir, welchen du willst, dann setze ich es um.
