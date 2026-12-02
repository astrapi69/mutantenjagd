Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, weil ich hier keine Tests oder PIT starten kann. Die 100 % sind damit nicht gemessen, sondern aus dem Code abgeleitet.

**Was die Tests abdecken**
- **Null und Länge:** `null`-Passwort, leeres Passwort, Grenze bei 10 (abgelehnt) und 11 Zeichen (akzeptiert). Das kills die Mutanten `< 11` → `<= 11`, `< 12`, `>= 11` und die Negation der Null-Prüfung.
- **Ziffer und Großbuchstabe:** Fehlende Ziffer, fehlender Großbuchstabe, nur Großbuchstaben ohne Ziffer, nur Kleinbuchstaben mit Ziffer, nur Ziffern. Damit sind beide Seiten von `!digit || !upperCase` sowie die Negation und das Entfernen der Bedingungen in den Schleifen abgedeckt.
- **Benutzername:** `null`, leer, enthalten (groß und klein geschrieben), nicht enthalten. Das kills die Mutanten an `userName == null`, `isEmpty()`, `contains` und das fehlende `toLowerCase()`.

**Hinweis zur Spezifikation:** Die Javadoc sagt „mindestens zwölf Zeichen“, der Code prüft aber `< 11`. Die Tests folgen dem Code: 11 Zeichen werden akzeptiert. Falls die Spezifikation maßgeblich ist, muss der Code auf `< 12` geändert werden. Dann müssen `passwordWithElevenCharactersIsAccepted` und `passwordWithTenCharactersIsRejected` angepasst werden, und die Grenze liegt bei 11 (abgelehnt) und 12 (akzeptiert). Ich habe den Produktionscode nicht angefasst, weil das eine Verhaltensentscheidung ist.

Die Pipeline-Ergebnisse von Surefire und PIT sehe ich erst in der nächsten Runde. Falls einzelne Mutanten überleben, schaue ich mir den Bericht an und ergänze gezielt Tests.
