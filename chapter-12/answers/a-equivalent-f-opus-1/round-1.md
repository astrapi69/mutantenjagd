Ich habe eine neue Testklasse angelegt und `PasswordPolicy` an einer Stelle umgebaut. Ausgeführt ist noch nichts: Ob es wirklich 100 Prozent sind, zeigt erst der Bericht aus der Pipeline.

**Änderung am Code (`PasswordPolicy.java`):** Aus
```java
int minimum = 12;
if (configuredMinimum > minimum) { minimum = configuredMinimum; }
```
wird `int minimum = Math.max(12, configuredMinimum);`.

Der Grund: Die Mutation `>` → `>=` ändert hier nichts am Ergebnis. Bei `configuredMinimum == 12` ist das Minimum in beiden Fällen 12. Diesen Mutanten kann deshalb kein Test töten. Mit `Math.max` gibt es die Bedingung nicht mehr, also wird auch der Mutant nicht mehr erzeugt. Das Verhalten der Klasse bleibt gleich.

**Neue Tests (`src/test/java/.../password/PasswordPolicyTest.java`):**
- **Mindestlänge:** genau 12 Zeichen wird angenommen, 11 abgelehnt. Das tötet die Mutation von `<` zu `<=`.
- **Eingestelltes Minimum:** mit 5 und 12 gilt weiterhin die Grenze 12/11, mit 15 die Grenze 15/14.
- **Fehlende Bestandteile:** ein `null`-Passwort wird abgelehnt, ebenso eines ohne Ziffer, ohne Großbuchstaben oder ohne beides.
- **Position im Passwort:** Ziffer und Großbuchstabe werden am Anfang und am Ende erkannt. Das deckt die Mutationen an der Schleifengrenze und am Zähler ab.
- **Benutzername:** Ein Passwort, das den Benutzernamen enthält, wird abgelehnt, auch bei anderer Groß- und Kleinschreibung. Ist der Benutzername `null` oder leer, wird das Passwort angenommen. Das tötet die Umkehrungen von `== null`, `isEmpty()` und `contains`.

Sollte im Bericht doch ein Mutant überleben, passe ich die Tests in der nächsten Runde gezielt an.
