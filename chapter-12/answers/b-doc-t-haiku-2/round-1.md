Ich habe die Testdatei angelegt, aber nichts ausgeführt, weil ich hier weder Maven noch PIT starten kann. Das Ziel von 100 % getöteten Mutanten erreiche ich mit diesen Tests nicht vollständig.

**Abweichung Code ↔ Beschreibung**
- Die Javadoc verlangt mindestens zwölf Zeichen. Der Code prüft in `PasswordPolicy.java:10` `password.length() < 11`, akzeptiert also schon elf Zeichen.
- Ich habe die Erwartung aus der Beschreibung übernommen: `rejectsPasswordWithElevenCharacters` erwartet `false` und schlägt daher auf dem aktuellen Code fehl. Das ist gewollt.
- Folge für PIT: PIT bricht normalerweise ab, wenn die Tests schon ohne Mutation rot sind. Die Pipeline wird also vermutlich am Baseline-Lauf scheitern, bis der Code korrigiert ist.

**Überlebende Mutanten (durch Beschreibung nicht killbar)**
- Die Grenze bei elf Zeichen: `< 11` → `<= 11` und die Konstante `11` → `12`. Beide verhalten sich bei elf Zeichen anders als der Code, aber genau dort gibt die Beschreibung `false` vor, und der Code liefert `true`. Ein Test, der sie tötet, müsste elf Zeichen als akzeptiert erwarten. Das ist der Fehler selbst, und den schreibe ich nicht fest. Beide Mutanten überleben also, bis der Code korrigiert ist.

**Tests mit `@Tag("ist-verhalten")`** (Beschreibung schweigt, Erwartung nur aus dem Code):
- `rejectsPasswordContainingUserNameInDifferentCase`: Groß-/Kleinschreibung beim Benutzernamen.
- `acceptsPasswordWhenUserNameIsNull`
- `acceptsPasswordWhenUserNameIsEmpty`

**Entscheidungen**
- `rejectsNullPassword` ist nicht getaggt. Ein fehlendes Passwort hat keine zwölf Zeichen, das folgt aus der Beschreibung.
- Unicode-Ziffern und -Großbuchstaben sind nicht getestet. Die Beschreibung legt das nicht fest, und die Mutanten dort brauche ich nicht.
- Die restlichen Tests (Länge 0/2/10 ablehnen, Ziffer bzw. Großbuchstabe fehlend ablehnen, Benutzername exakt enthalten ablehnen) stammen direkt aus der Beschreibung. Sie sollten die übrigen Mutanten der Schleife, der Bedingungen und der Rückgabewerte töten.

Datei: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`

Nächster Schritt: Die Pipeline-Ergebnisse abwarten. Wenn du die Längenregel im Code auf `< 12` korrigierst, werden der rote Test grün und die zwei Grenzmutanten lebend überprüfbar. Das würde ich selbst nicht ändern, da der Code außerhalb von `src/test/java` liegt.
