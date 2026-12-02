Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 15 Tests angelegt. 100 Prozent werden mit diesem Code nicht erreicht. Wegen einer Abweichung zwischen Code und Beschreibung bleibt ein Test rot, und das blockiert voraussichtlich den PIT-Lauf.

## Abweichung zwischen Code und Beschreibung

Laut Javadoc braucht ein Passwort **mindestens zwölf Zeichen**. Der Code prüft aber `password.length() < 11` (`PasswordPolicy.java:10`) und nimmt damit schon Passwörter mit **elf** Zeichen an.

- Der Test `rejectsPasswordWithElevenCharacters` erwartet laut Beschreibung `false`. Gegen den jetzigen Code schlägt er fehl. Ich habe die Erwartung nicht an den Code angepasst.
- **Was das für die Pipeline heißt:** Surefire wird rot. PIT bricht ab, wenn die Tests schon ohne Mutation fehlschlagen. Es wird also voraussichtlich gar keine Mutationsquote ausgegeben.
- **Ein Mutant bleibt auch danach unerreichbar:** Der Grenz-Mutant `< 11` → `<= 11` verhält sich nur bei Länge 11 anders als der Code. Töten könnte ihn nur ein Test, der ein Passwort mit elf Zeichen annimmt, und der widerspräche der Beschreibung.

Mit `< 12` statt `< 11` wird der Test grün, und alle Mutanten lassen sich töten, ohne von der Beschreibung abzuweichen. Ich habe den Produktivcode bewusst nicht geändert, weil das deine Entscheidung ist. Soll ich die Korrektur einbauen?

## Was die Tests abdecken

**Aus der Beschreibung abgeleitet (ohne Tag):**
- Länge: 12 Zeichen werden angenommen, 11 und 10 abgelehnt.
- Ziffer und Großbuchstabe: Fehlt einer davon oder fehlen beide, wird abgelehnt. Steht die einzige Ziffer oder der einzige Großbuchstabe am letzten Zeichen, wird angenommen. Das prüft, dass die Schleife das letzte Zeichen erreicht.
- Benutzername: Enthält das Passwort den Namen, wird abgelehnt, sonst angenommen.

**Ohne Beschreibung, nur aus dem Code abgelesen (`@Tag("ist-verhalten")`):**
- Der Benutzername wird auch in anderer Groß- und Kleinschreibung erkannt.
- Ein Passwort `null` wird abgelehnt.
- Ist der Benutzername `null` oder leer, wird die Namensprüfung übersprungen. Wörtlich genommen hieße „enthält den Benutzernamen“ bei einem leeren Namen „ist immer enthalten“.

Diese vier Fälle sollte die Beschreibung festlegen, damit die Tags wegfallen können.
