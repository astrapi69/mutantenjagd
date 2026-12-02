Ich habe die Testklasse `PasswordPolicyTest` angelegt, aber nichts ausgeführt. Die Erwartungswerte habe ich von Hand gegen den Code geprüft, `mvn` und PIT laufen erst in deiner Pipeline.

**Datei:** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`

Es gab vorher keine Tests für diese Klasse. Die 24 Tests decken diese Mutantenklassen ab:

- **Längengrenze** (`password.length() < 11`): Länge 10 wird abgelehnt, 11 und 12 werden akzeptiert. Damit sterben Grenzmutanten wie `<=` oder `<`→`==`.
- **`password == null`**: null und leeres Passwort werden abgelehnt.
- **Ziffern-Erkennung**: Ziffer am Anfang, in der Mitte und am Ende wird erkannt; ohne Ziffer wird abgelehnt. Das killt negierte Bedingungen und entfernte Zuweisungen von `digit`.
- **Großbuchstaben-Erkennung**: Großbuchstabe in der Mitte und am Ende wird erkannt; ohne Großbuchstaben wird abgelehnt.
- **`!digit || !upperCase`**: Jeweils nur eine fehlende Anforderung wird abgelehnt. Das killt `||`→`&&` und die Negationen.
- **Benutzername**: null und leer werden ignoriert; nicht enthalten wird akzeptiert; enthalten wird abgelehnt. Die Groß-/Kleinschreibung wird in beide Richtungen geprüft, damit `toLowerCase()` auf Passwort und auf Benutzername einzeln mutiert nicht überlebt.
- **Rückgabewerte**: Akzeptanz- und Ablehnungspfade prüfen `true` und `false` explizit.

**Hinweis zu einer Unstimmigkeit:** Der Javadoc von `PasswordPolicy` verlangt „at least twelve characters“, der Code prüft aber `length() < 11`, also werden 11 Zeichen akzeptiert. Ich habe die Tests am tatsächlichen Verhalten des Codes ausgerichtet (11 akzeptiert, 10 abgelehnt) und die Produktionsklasse nicht geändert. Falls 12 die gewollte Regel ist, muss der Code auf `< 12` und der Test `elevenCharactersAreAccepted` entsprechend angepasst werden. Das sag mir bitte, dann ziehe ich das nach.

Ich warte auf den PIT-Bericht. Falls Mutanten überleben, passe ich die Tests anhand der Mutantenliste an.
