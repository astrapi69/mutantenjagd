Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` neu angelegt. Ausführen konnte ich nichts. Ein Test wird rot sein, weil der Code an einer Stelle von der Beschreibung abweicht. Deshalb erreicht der jetzige Stand die 100 Prozent nicht.

## Abweichung zwischen Code und Beschreibung

Laut Javadoc braucht ein Passwort **mindestens zwölf Zeichen**. Der Code prüft in `PasswordPolicy.java:10` aber `password.length() < 11` und nimmt damit schon Passwörter mit **elf Zeichen** an.

Der Test `rejectsPasswordWithElevenCharacters` erwartet nach der Beschreibung, dass ein Passwort mit elf Zeichen abgelehnt wird. Gegen den jetzigen Code ist er rot, und so habe ich ihn stehen lassen. Am Produktionscode habe ich nichts geändert, weil das eine Entscheidung über das fachliche Verhalten ist.

**Folge für PIT:** PIT verlangt, dass die Tests ohne Mutation grün sind. Mit diesem roten Test bricht der Lauf wahrscheinlich ab und liefert keinen Mutation Score. Sie haben zwei Möglichkeiten:
- **Code korrigieren** auf `password.length() < 12`. Das empfehle ich, weil es der Beschreibung entspricht. Dann sollten alle Tests grün sein, und die Tests sind darauf ausgelegt, alle Mutanten zu töten. Den Mutanten an der Grenze tötet dann `acceptsPasswordWithExactlyTwelveCharacters`.
- **Code so lassen**: Dann bleibt der Test rot, und PIT liefert keinen Mutation Score.

Sagen Sie mir, ob ich die Korrektur übernehmen soll.

## Tests nach der Beschreibung
- Genau zwölf Zeichen werden angenommen, elf und sehr kurze Passwörter werden abgelehnt, längere angenommen.
- Ohne Ziffer oder ohne Großbuchstaben wird das Passwort abgelehnt. Ein Test hat die Ziffer vorn und den Großbuchstaben hinten, damit die Schleife bis zum Ende laufen muss.
- Enthält das Passwort den Benutzernamen, wird es abgelehnt, sonst angenommen.

## Tests mit `@Tag("ist-verhalten")`
Diese Fälle regelt die Beschreibung nicht, die Erwartung habe ich nur aus dem Code abgelesen:
- Ein Passwort `null` wird abgelehnt.
- Ist der Benutzername `null` oder leer, wird ein sonst gültiges Passwort angenommen.
- Der Vergleich mit dem Benutzernamen beachtet keine Groß- und Kleinschreibung (`"AbcMAXdefgh1"` mit `"max"` wird abgelehnt).
