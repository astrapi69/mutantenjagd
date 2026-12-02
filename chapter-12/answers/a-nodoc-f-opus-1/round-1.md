Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt ist noch nichts. Ob wirklich alle Mutanten getötet werden, zeigt erst der PIT-Bericht aus der Pipeline.

Die `pom.xml` legt keine Mutatoren fest, also nutzt PIT seine Standardmenge. Ich habe jeden Zweig von `accepts` durchgespielt und erwarte keinen äquivalenten Mutanten. Die 14 Tests decken Folgendes ab:

- **Passwort `null`:** wird abgelehnt. Wird `== null` zu `!= null` mutiert, kommt es zu einer NullPointerException, und PIT zählt den Mutanten als getötet.
- **Längengrenze bei 11 Zeichen:** ein Passwort mit 10 Zeichen wird abgelehnt, eines mit genau 11 angenommen. Das tötet die Mutation von `<` zu `<=` und die Negation der Bedingung.
- **Schleife:** Mutiert PIT `i < length` zu `i <= length` oder `i++` zu `i--`, liest `charAt` außerhalb des Strings und wirft eine Exception. Jeder Test, der bis zur Schleife kommt, tötet diese Mutanten. Zusätzlich gibt es Tests, bei denen Ziffer und Großbuchstabe ganz vorne oder ganz hinten stehen.
- **Ziffer und Großbuchstabe:** Je ein Test ohne Ziffer, ohne Großbuchstaben und ohne beides. Diese Passwörter enthalten jeweils andere Zeichen. Deshalb würden sie angenommen, falls PIT `isDigit` oder `isUpperCase` negiert, und der Mutant fällt auf.
- **Benutzername:** `null` und leer werden angenommen. Ist der Name im Passwort enthalten, wird es abgelehnt, auch bei abweichender Groß- und Kleinschreibung. Ist er nicht enthalten, wird es angenommen. Damit sind die Negationen von `== null`, `isEmpty` und `contains` getötet.
- **Rückgabewerte:** Es gibt Tests, die `true` erwarten, und Tests, die `false` erwarten. Die Mutanten, die den Rückgabewert durch eine Konstante ersetzen, werden also ebenfalls getötet.

Falls im Bericht doch ein Mutant überlebt, ergänze ich in der nächsten Runde einen passenden Test.
