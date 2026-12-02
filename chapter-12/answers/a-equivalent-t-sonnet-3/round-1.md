Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob 100 Prozent erreicht sind, zeigt erst der Pipeline-Bericht.

Vorher gab es unter `src/test` keine Tests. Die Tests decken diese Fälle ab:
- **Längengrenzen:** 11 und 12 Zeichen mit Standardminimum, außerdem konfigurierte Minima von 5, 12, 13 und 15, jeweils an der Grenze.
- **Null-Passwort:** wird abgelehnt, mit und ohne Benutzername.
- **Zeichenklassen:** fehlende Ziffer, fehlender Großbuchstabe und beides fehlend werden abgelehnt. Ziffer und Großbuchstabe am Anfang oder am Ende werden akzeptiert.
- **Benutzername:** wird abgelehnt, wenn er im Passwort steckt, auch bei abweichender Groß-/Kleinschreibung in Passwort oder Benutzername. Ein Passwort ohne Benutzername wird akzeptiert, ebenso `null` und der leere String als Benutzername.

Ein Mutant bleibt voraussichtlich übrig: `configuredMinimum > minimum` zu `>=` zu ändern, ist äquivalent. Bei einem konfigurierten Minimum von 12 ergibt sich in beiden Fällen 12, kein Test kann den Unterschied sehen. Falls PIT ihn als überlebend meldet, ist das der Grund. Wegbekommen würde ich ihn nur durch eine Änderung an `PasswordPolicy`, und die ist mir verboten.
