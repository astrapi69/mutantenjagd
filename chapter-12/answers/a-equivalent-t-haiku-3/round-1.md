Die Testklasse liegt unter `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Ich habe nichts außerhalb von `src/test/java` geändert und die Tests nicht ausgeführt, weil ich hier kein Maven oder PIT starten kann.

**Was die Tests abdecken**

- **Mindestlänge** (Zeile 16–20): 11 Zeichen werden abgelehnt, 12 und 13 akzeptiert. Dazu `PasswordPolicy` mit 5, -1, 12, 13 und 16. Damit sind die Grenzen `<`/`<=`, die Negation und der Konstante-12-Pfad abgedeckt.
- **Null-Passwort** (Zeile 20–21): Die Null-Prüfung wird mit und ohne Benutzername getestet. Das erkennt auch die negierte Bedingung, die eine NullPointerException auslösen würde.
- **Ziffer und Großbuchstabe** (Zeile 23–36): Fehlende Ziffer, fehlender Großbuchstabe, beides fehlt, nur Ziffern, Sonderzeichen als Ersatz für Ziffer bzw. Großbuchstabe. Das deckt die `isDigit`-, `isUpperCase`- und `||`-Zweige ab.
- **Schleife** (Zeile 25–33): Passwörter mit Ziffer und Großbuchstaben an verschiedenen Positionen. Sie prüfen Start, Ende und Mitte, damit `i++`, `i--`, `<` und `<=` unterscheidbar sind.
- **Benutzername** (Zeile 37–38): Groß-/Kleinschreibung auf beiden Seiten, Benutzername als ganzes Passwort, teilweise Übereinstimmung, `null` und leerer String.

**Ein Mutant wird voraussichtlich überleben**

In Zeile 17 (`configuredMinimum > minimum`) ergibt die Mutation zu `>=` dasselbe Ergebnis: Ist beide Werte gleich, wird `minimum` mit demselben Wert überschrieben. Das ist ein äquivalenter Mutant, und kein Test kann ihn töten. Die Quelldatei darf ich nicht ändern, deshalb bleibt die Zahl der überlebenden Mutanten bei 1 statt 0. Ich halte es für sinnvoller, dir das offen zu sagen, als Tests zu schreiben, die so tun, als würden sie ihn töten.

**Offen**

Ob die Analyse stimmt, zeigt erst der PIT-Bericht aus der Pipeline. Ich erwarte, dass alle anderen Mutanten getötet werden. Wenn der Bericht etwas anderes zeigt, schaue ich mir die überlebenden Mutanten an und ergänze Tests.
