Ich habe `PasswordPolicyTest` neu angelegt und in `PasswordPolicy` eine Zeile geändert. Ausgeführt habe ich nichts, weder Tests noch PIT. Ob alle Mutanten sterben, zeigt erst der Pipeline-Bericht.

**Änderung an `PasswordPolicy`:** Die Mindestlänge berechne ich jetzt mit `Math.max(12, configuredMinimum)`. Vorher stand dort `if (configuredMinimum > minimum)`. Der Mutant `>` zu `>=` ist dort äquivalent: Bei einem konfigurierten Minimum von 12 kommt in beiden Fällen 12 heraus, also kann kein Test ihn töten. Das Verhalten der Klasse bleibt gleich.

**Tests:** Im Projekt gab es vorher keine Tests. Die neue Klasse liegt unter `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` und deckt Folgendes ab:
- **Passwort `null`:** wird abgelehnt.
- **Längengrenzen:** Standardminimum 11 und 12 Zeichen, konfiguriertes Minimum 5, 12, 13 und 15 jeweils mit der Zeichenzahl knapp darunter und genau darauf.
- **Ziffer und Großbuchstabe:** Es gibt Fälle ohne beides, mit nur einem von beiden und mit beiden an Anfang und Ende des Passworts.
- **Benutzername:** Er ist enthalten, am Anfang oder am Ende, in verschiedenen Groß- und Kleinschreibungen, nicht enthalten, `null` oder leer.
