Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt ist noch nichts; ob alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

**Es gibt keine Beschreibung der Klasse.** Im Projekt liegen nur `pom.xml` und `PasswordPolicy.java`, ohne Javadoc, README oder sonstige Doku. Deshalb habe ich jede Erwartung aus dem Code abgelesen, und **alle 12 Tests** tragen `@Tag("ist-verhalten")`. Aus demselben Grund kann ich keine Abweichung zwischen Beschreibung und Code melden. Die Tests halten nur fest, was der Code jetzt tut, und sagen nichts darüber, ob das gewollt ist.

**Die Regeln, die ich aus dem Code abgelesen habe:**
- Ein Passwort, das `null` ist oder weniger als 11 Zeichen hat, wird abgelehnt. Geprüft ist die Grenze: 10 Zeichen werden abgelehnt, 11 angenommen.
- Das Passwort braucht mindestens eine Ziffer und einen Großbuchstaben. Ein Test lässt je eins davon weg, andere setzen sie an den Anfang oder ans Ende.
- Ist der Benutzername `null` oder leer, wird er nicht geprüft.
- Enthält das Passwort den Benutzernamen, wird es abgelehnt, unabhängig von Groß- und Kleinschreibung. Getestet ist das in beide Richtungen, dazu ein Gegenbeispiel, in dem der Name nicht vorkommt.

Diese Tests sollten alle Mutanten töten, die PIT standardmäßig erzeugt. Was dabei vorkommt, ist aus dem Code abgeleitet:
- umgekehrte Bedingungen
- die Grenze `<` zu `<=` bei der Länge und in der Schleife
- verändertes Hochzählen der Schleife
- vertauschte Rückgabewerte `true`/`false`

Die `pom.xml` habe ich nicht geändert. PIT leitet die Zielklassen aus der groupId `io.github.astrapi69` ab, und das passt zum Paket.

**Bitte prüft fachlich:** Ob 11 Zeichen als Mindestlänge gewollt sind und ob ein leerer Benutzername wirklich nicht geprüft werden soll, kann nur jemand sagen, der die Anforderungen kennt. Wenn eine Beschreibung nachgeliefert wird, gleiche ich die Tests mit ihr ab und entferne die Tags, wo sie nicht mehr passen.
