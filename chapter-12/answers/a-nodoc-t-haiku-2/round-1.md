Ich habe die Testklasse angelegt: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Ausgeführt habe ich nichts, weil ich hier keine Tests und kein PIT starten kann. Die 100 % sind also nicht gemessen, sondern durch Lesen des Codes abgeleitet.

**Was die Tests abdecken**

Ich habe die Mutationen durchgegangen, die PIT auf `PasswordPolicy.accepts` anwendet (Bedingungen negieren, Grenzen verschieben, `i++` ändern, Rückgabewerte tauschen), und dafür Testfälle gewählt:

- **`null` und Länge:** `null`-Passwort → `false`. Länge 10 → `false`, Länge 11 → `true`, Länge 12 → `true`. Das trifft `< 11` als Grenzwert und als Negation.
- **Ziffernregel:** keine Ziffer → `false`. Ziffer nur am Anfang oder nur am Ende → `true`.
- **Großbuchstabenregel:** kein Großbuchstabe → `false`. Großbuchstabe nur am Anfang oder nur am Ende → `true`.
- **Kombinationen:** nur Kleinbuchstaben, nur Großbuchstaben, nur Ziffern, Ziffer ohne Großbuchstabe, Großbuchstabe ohne Ziffer. Damit wird jede Hälfte von `!digit || !upperCase` einzeln geprüft.
- **Benutzername:** `null` und `""` blockieren nichts. Nicht enthalten → `true`. Enthalten in gleicher Schreibweise, anderer Groß-/Kleinschreibung, als ganzes Passwort oder als Teilstring → `false`. Ein Name, der nur ähnlich klingt (`Geheimnis`), wird nicht geblockt.

**Entscheidungen**

- Ich habe JUnit-Jupiter-Assertions ohne `@ParameterizedTest` verwendet, damit die Datei ohne zusätzliche Abhängigkeiten auskommt. Die Testmethoden haben sprechende `@DisplayName`s.
- Die Testnamen und Kommentare sind auf Englisch, passend zu gängiger Java-Konvention. Wenn ihr Deutsch bevorzugt, passe ich das an.

**Was ich nicht prüfen konnte**

Ob PIT wirklich 100 % erreicht, zeigt erst der Pipeline-Bericht. Die Stellen, an denen ich am ehesten einen überlebenden Mutanten erwarte, sind die Negationen der Schleifenbedingung und die Sprungbefehle hinter den `||`-Ketten. Sollte PIT dort Überlebende melden, sag mir die Zeilen aus dem Bericht und ich ergänze gezielte Fälle.
