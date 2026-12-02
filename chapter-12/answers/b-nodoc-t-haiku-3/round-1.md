Ich habe die Testklasse angelegt, aber nichts ausgeführt, weil ich hier weder Maven noch PIT starten kann. Ob alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

**Datei:** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` (23 Tests, alle mit `@Tag("ist-verhalten")`)

**Wichtigste Meldung: Die Beschreibung der Klasse fehlt.** Im Projekt gibt es keine Javadoc zu `PasswordPolicy`, keine README und keine Spezifikation, nur die Klasse selbst und die `pom.xml`. Deshalb:
- Ich konnte nicht prüfen, ob der Code von einer Beschreibung abweicht. Diese Prüfung steht also aus, und es gibt keine Abweichung, die ich melden könnte.
- Alle Erwartungen stammen aus dem Code, daher trägt jeder Test das Tag `ist-verhalten`. Der Klassenkommentar sagt das ebenfalls.

**Was der Code verlangt, und was die Tests daher erwarten:**
- `null` oder leeres Passwort wird abgelehnt.
- Mindestlänge 11 (10 Zeichen werden abgelehnt, 11 akzeptiert).
- Mindestens eine Ziffer und ein Großbuchstabe sind nötig.
- Ist ein Benutzername gesetzt, darf er nicht im Passwort vorkommen, ohne Unterscheidung von Groß- und Kleinschreibung. `null` und `""` als Benutzername sind erlaubt.

**Abgedeckte Mutanten-Gruppen:**
- Längengrenze und `||`/`&&` bei der Null- und Längenprüfung.
- Die Schleife und die Setzung von `digit` und `upperCase`, inklusive Varianten, die nur eine der beiden Bedingungen treffen.
- `!digit || !upperCase` mit allen drei Kombinationen.
- Benutzernamenprüfung: `null`, `isEmpty`, `contains`, `toLowerCase` auf beiden Seiten und Rückgabewerte.

**Offene Punkte:**
- Ob alle Mutanten getötet werden, weiß ich nicht. Der PIT-Bericht zeigt es, und ich passe die Tests dann an.
- Bei Bedarf sollte jemand die Beschreibung der Klasse nachreichen. Mit ihr könnte ich die Tags für die Tests setzen, deren Erwartung dann belegt ist, und die Abweichungen prüfen. Ein Beispiel für so eine offene Frage: `Character.isDigit` akzeptiert auch Ziffern anderer Schriftsysteme. Ob das gewollt ist, lässt sich ohne Beschreibung nicht entscheiden.
