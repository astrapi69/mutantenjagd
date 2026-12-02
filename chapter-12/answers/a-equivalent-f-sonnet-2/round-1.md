Ich habe `PasswordPolicyTest` mit 12 Tests angelegt und eine Zeile in `PasswordPolicy` umgebaut. Ausgeführt habe ich nichts, ob alle Mutanten sterben, zeigt erst der PIT-Bericht.

**Änderung in `PasswordPolicy`:** Die Mindestlänge wird jetzt mit `Math.max(12, configuredMinimum)` berechnet. Vorher stand dort `if (configuredMinimum > minimum)`. Der Mutant `>` zu `>=` war äquivalent: Bei einem konfigurierten Minimum von 12 kommt in beiden Fällen 12 heraus. Kein Test kann ihn töten, deshalb habe ich die Zeile umgeschrieben. Das Verhalten ist gleich geblieben.

**Was die Tests abdecken:**
- **Längengrenzen:** genau 12 Zeichen werden akzeptiert, 11 abgelehnt. Bei konfigurierten Minima von 5, 12 und 15 prüfe ich jeweils knapp unter und genau auf der Grenze. Dazu kommt ein `null`-Passwort.
- **Ziffer und Großbuchstabe:** Ein Passwort ohne Ziffer und eines ohne Großbuchstaben werden abgelehnt. Steht die Ziffer oder der Großbuchstabe am Ende bzw. am Anfang, wird er trotzdem gefunden.
- **Benutzername:** Enthält das Passwort den Namen, wird es abgelehnt, auch bei abweichender Groß- und Kleinschreibung in beide Richtungen. Ein Benutzername mit `null` oder leer wird ignoriert.

Die Tests liegen unter `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Bleiben im Bericht Mutanten übrig, schicke ich dir gern die nächste Runde.
