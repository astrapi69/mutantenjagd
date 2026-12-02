Die Pipeline hat 14 von 15 Mutanten getötet (93 %). Der eine überlebende Mutant war zu erwarten. Er sitzt an der Längengrenze: `PasswordPolicy.accepts`, Zeile 10, "changed conditional boundary" (`< 11` → `<= 11`).

**Warum er überlebt:** Der Code lehnt Passwörter unter 11 Zeichen ab, die Beschreibung verlangt mindestens 12. Der Mutant verschiebt die Grenze auf 12 und liegt damit näher an der Beschreibung als das Original. Töten würde ihn nur ein Test, der ein Passwort mit genau 11 Zeichen akzeptiert. Das widerspricht der Beschreibung, deshalb schreibe ich diesen Test nicht.

**Der deaktivierte Test:** `rejectsPasswordWithElevenCharacters` (11 Zeichen müssen abgelehnt werden) ist weiterhin `@Disabled`. Er ist der einzige übersprungene Test der Suite.

**Was für 100 % fehlt:** Ein Code-Fix, den ich nicht machen darf, weil ich nur unter `src/test/java` ändern darf.
1. In `PasswordPolicy.java:10` muss `password.length() < 11` zu `password.length() < 12` werden.
2. Danach nimmst du `@Disabled` und den ungenutzten Import in `PasswordPolicyTest` heraus.
3. Dann ist der Test grün und tötet den Mutanten an der Grenze. Die übrigen 14 Mutanten sind bereits getötet, es wären also 15 von 15.

Ich kann das Entfernen von `@Disabled` übernehmen, sobald der Code korrigiert ist.
