Ich habe `PasswordPolicyTest.java` angelegt. 100 % getötete Mutanten erreiche ich mit diesen Regeln nicht. Ausführen konnte ich nichts, die Aussagen unten beruhen allein auf dem Lesen von Code und Tests.

**Abweichung zwischen Beschreibung und Code**
- Javadoc: „at least twelve characters“. Code (`PasswordPolicy.java:10`): `password.length() < 11`. Das Passwort mit 11 Zeichen wird akzeptiert, die Beschreibung verlangt Ablehnung.
- Dazu gehört `rejectsPasswordWithElevenCharacters`. Dieser Test ist absichtlich rot. Ich habe die Erwartung nicht an den Code angepasst.

**Vorgehen**
- Die Javadoc ist die einzige Beschreibung im Projekt. Es gibt keine README und keine weitere Doku.
- Tests ohne Tag stammen aus der Beschreibung: Länge 0, 10, 11 und 12, fehlende Ziffer, fehlender Großbuchstabe, beides fehlend, Benutzername enthalten und nicht enthalten.
- Mit `@Tag("ist-verhalten")` markiert sind vier Tests, deren Erwartung nur aus dem Code stammt:
  - `null` als Passwort wird abgelehnt
  - `null` als Benutzername wird akzeptiert
  - leerer Benutzername wird akzeptiert
  - Benutzername-Vergleich ist groß-/kleinschreibungsunabhängig

**Erwartete Ergebnisse in der Pipeline**
- `rejectsPasswordWithElevenCharacters` schlägt fehl. Das ist die gemeldete Abweichung.
- PIT prüft zuerst die Tests ohne Mutation. Mit einem roten Test läuft das wahrscheinlich in einen Abbruch („tests fail without mutation“), dann liefert PIT keinen Mutationsbericht. Das kann ich hier nicht prüfen.

**Mutant, der mit diesen Regeln überlebt**
- Der Grenzmutant `length < 11` → `length <= 11` unterscheidet sich vom Original nur bei Länge 11. Um ihn zu töten, bräuchte ich einen Test, der 11 Zeichen akzeptiert. Das wäre eine Erwartung aus dem Code gegen die Beschreibung, und das verbietet Regel 1. Er bleibt also am Leben, bis der Code an die Beschreibung angepasst wird.

Die Entscheidung liegt bei dir: Soll der Code auf `length() < 12` geändert werden? Dann werden der rote Test grün und der Grenzmutant tötbar. Ich habe den Code nicht angefasst, weil du nur die Tests verlangt hast.
