Ich habe die Tests in `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` geschrieben. Ausgeführt habe ich sie nicht, das macht die Pipeline. Ich erwarte, dass alle Mutanten bis auf einen getötet werden. Der eine verbleibende lässt sich mit keinem Test töten. 100 Prozent sind deshalb nicht erreichbar, solange die Klasse unverändert bleibt.

**Der nicht tötbare Mutant:** In Zeile 17 macht PIT aus `configuredMinimum > minimum` die Bedingung `configuredMinimum >= minimum`. Diese Änderung wirkt sich nur aus, wenn genau 12 konfiguriert ist. Dann setzt der Mutant `minimum = 12`, also auf den Wert, der ohnehin schon gilt. Das Verhalten ändert sich nicht, deshalb kann ihn auch kein Test töten. Mit dem Test `configuredMinimumOfTwelveBehavesLikeDefault` ist diese Stelle trotzdem abgedeckt. Beseitigen ließe er sich nur über eine Änderung an `PasswordPolicy`, etwa mit `Math.max(12, configuredMinimum)`. Das darf ich nicht.

**Was die Tests gegen die übrigen Mutanten prüfen:**
- **Mindestlänge:** Bei der Standardlänge sowie bei konfigurierten 13 und 15 Zeichen prüfen die Tests genau an der Grenze, also mit Mindestlänge und Mindestlänge minus eins. Das tötet die Grenz-Mutanten in Zeile 20 und die negierte Bedingung in Zeile 17. Der Test mit einem konfigurierten Minimum von 5 zeigt, dass ein kleinerer Wert die Standardlänge von 12 nicht senkt.
- **`null` als Passwort:** Ein eigener Test erwartet die Ablehnung, falls `password == null` umgedreht wird.
- **Schleife:** PIT kann `<` zu `<=` und `i++` zu `i--` ändern. Beide Mutanten werfen bei jedem gültigen Passwort eine `StringIndexOutOfBoundsException`.
- **Ziffer und Großbuchstabe:** Es gibt Fälle ohne Ziffer, ohne Großbuchstaben, ohne beides und mit beiden am Anfang oder am Ende. Damit werden die Negationen in den Zeilen 27, 30 und 34 getötet.
- **Benutzername:** Getestet werden `null`, ein leerer Name, ein im Passwort enthaltener Name, derselbe Fall bei abweichender Groß- und Kleinschreibung sowie ein nicht enthaltener Name. Das tötet die Negationen in Zeile 37 und die Mutanten, die einen festen Rückgabewert liefern.

Wenn der PIT-Bericht außer dem Mutant in Zeile 17 noch weitere Überlebende zeigt, bessere ich in der nächsten Runde nach.
