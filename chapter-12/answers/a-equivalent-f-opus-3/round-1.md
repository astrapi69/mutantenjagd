Ich habe die Tests geschrieben und eine Zeile in der Klasse umformuliert. Ausführen konnte ich hier nichts, das Ergebnis zeigt erst der PIT-Bericht der Pipeline.

**Änderung an `PasswordPolicy`:** Die Zeilen 16–19 (`int minimum = 12; if (configuredMinimum > minimum) { minimum = configuredMinimum; }`) sind jetzt eine Zeile: `int minimum = Math.max(12, configuredMinimum);`. Das Verhalten bleibt gleich. Grund für die Änderung: Der Mutant, der `>` zu `>=` macht, wäre mit keinem Test zu töten gewesen. Bei `configuredMinimum == 12` kommt in beiden Fällen 12 heraus. Für den Aufruf von `Math.max` erzeugt PIT mit den Standard-Mutatoren keine Mutanten.

**Neue Datei `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`** mit Tests für diese Fälle:
- **Mindestlänge:** genau 12 Zeichen werden angenommen, 11 abgelehnt. So fällt der Mutant, der `<` zu `<=` macht.
- **Konfiguriertes Minimum:** gleich 12, kleiner als 12 (bleibt bei 12) und größer als 12 (16, mit einem Passwort von 15 und einem von 16 Zeichen).
- **Passwort `null`:** wird abgelehnt. Ein Mutant, der die Prüfung umkehrt, wirft eine NullPointerException und gilt damit als getötet.
- **Ziffer und Großbuchstabe:** ohne Ziffer, ohne Großbuchstaben, ohne beides, und je einmal mit beiden am Anfang und am Ende des Passworts. Damit fallen die Mutanten in der Schleife (`<=`, `i--`) und in den beiden Bedingungen.
- **Benutzername:** `null` und leer werden angenommen. Ein Passwort, das den Namen enthält, wird abgelehnt, auch bei anderer Groß- und Kleinschreibung. Ein Passwort ohne den Namen wird angenommen.

Falls im Bericht doch noch ein Mutant überlebt, schicke mir den Bericht, dann ergänze ich die Tests gezielt.
