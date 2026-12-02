Ich habe `PasswordPolicyTest.java` unter `src/test/java/io/github/astrapi69/mutantenjagd/password/` angelegt. Ausgeführt habe ich nichts; die Mutanten-Abdeckung ist also aus dem Code abgeleitet, nicht gemessen.

**Abweichung Code ↔ Beschreibung (gemeldet, nicht angepasst)**
- Die Beschreibung verlangt mindestens **zwölf** Zeichen. `accepts()` prüft `password.length() < 11`, akzeptiert also Passwörter mit elf Zeichen.
- `rejectsPasswordWithElevenCharacters` folgt der Beschreibung und ist daher gegen den aktuellen Code **rot**. Der Test steht im Code mit einem Kommentar zur Abweichung.
- Mögliches Problem für die Pipeline: PIT startet nur gegen eine grüne Baseline. Mit diesem roten Test kann der PIT-Lauf daher abbrechen, bevor er Mutanten misst. Das solltest du vor der Messung wissen.

**Tests mit `@Tag("ist-verhalten")`**
- `rejectsUserNameInDifferentCase`: Die Beschreibung sagt nichts über Groß-/Kleinschreibung beim Benutzernamen.
- `acceptsAnyPasswordWhenUserNameIsNull`: Die Beschreibung erwähnt `null` nicht.
- `acceptsAnyPasswordWhenUserNameIsEmpty`: Die Beschreibung lässt offen, ob ein leerer Name jedes Passwort ablehnt, weil jedes Passwort die leere Zeichenkette enthält. Der Code akzeptiert, das ist mehrdeutig.

Ohne Tag geblieben sind `rejectsNullPassword` und die übrigen Tests, weil ihre Erwartung direkt aus der Beschreibung folgt.

**Erwartete Überlebende: nicht 100 %**
- Der Mutant `length <= 11` (Grenzwert-Mutation in Zeile 10) bleibt vermutlich am Leben. Er unterscheidet sich vom Original nur bei genau elf Zeichen. Töten ließe sich er nur mit einem Test, der elf Zeichen **akzeptiert**. Das widerspräche der Beschreibung, deshalb habe ich keinen solchen Test geschrieben.
- Die übrigen Mutanten (Null-Prüfung, Längenvergleich mit `>=`, Schleifengrenze und `i--`, Ziffern- und Großbuchstaben-Negation, Rückgabewerte, Benutzernamen-Zweige) sollten durch die Tests abgedeckt sein. Das habe ich nur aus dem Code abgeleitet.

Bitte melde mir den PIT-Bericht in der nächsten Runde. Falls der Elf-Zeichen-Fehler die Messung blockiert oder der Mutant überlebt, entscheide ich dann, wie wir weitermachen.
