Ich habe zwei Dinge geändert. Ausgeführt habe ich nichts, ob wirklich 100 % erreicht sind, zeigt erst der PIT-Bericht der Pipeline.

**1. Eine kleine Umstellung in `PasswordPolicy.java`.** Die Mindestlänge wurde bisher so bestimmt:
```java
int minimum = 12;
if (configuredMinimum > minimum) { minimum = configuredMinimum; }
```
Dabei entsteht ein Mutant, den kein Test töten kann: PIT macht aus `>` ein `>=`. Bei `configuredMinimum == 12` kommt in beiden Fällen 12 heraus, das Verhalten ist also gleich. Mit diesem Mutanten wären 100 % nicht erreichbar. Ich habe die Stelle deshalb durch `int minimum = Math.max(12, configuredMinimum);` ersetzt. Das Verhalten bleibt gleich, und die Standard-Mutatoren von PIT verändern diesen Aufruf nicht.

**2. Neue Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`.** Sie prüft gezielt die Stellen, an denen Mutanten entstehen:
- **Längengrenze:** 12 Zeichen werden angenommen, 11 abgelehnt. Das tötet die Mutanten, die `<` zu `<=` machen oder die Bedingung umkehren.
- **Eingestelltes Minimum:** Ein Minimum unter 12 senkt die Grenze nicht, bei genau 12 gilt dasselbe wie ohne Einstellung. Bei 15 werden 13 und 14 Zeichen abgelehnt und 15 angenommen.
- **`null` als Passwort** wird abgelehnt.
- **Ziffer und Großbuchstabe:** Fehlt eines von beiden, wird abgelehnt. Beide werden am Anfang wie am Ende des Passworts erkannt. Die Mutanten an der Schleife (`<=` statt `<`, `i--` statt `i++`) führen zu einer Exception und fallen dadurch auf.
- **Benutzername:** Ist er im Passwort enthalten, wird abgelehnt, auch bei anderer Groß- und Kleinschreibung. Ist er `null` oder leer, wird angenommen.

Falls der Bericht doch noch überlebende Mutanten zeigt, ergänze ich die Tests in der nächsten Runde.
