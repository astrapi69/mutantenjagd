Ich habe `PasswordPolicyTest` angelegt. Ausgeführt habe ich nichts, weder die Tests noch PIT. Ob alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

Die Tests decken diese Fälle ab:
- **Null-Passwort:** wird abgelehnt, mit und ohne Benutzername.
- **Längengrenze:** 10 Zeichen werden abgelehnt, 11 und 12 akzeptiert.
- **Ziffer und Großbuchstabe:** Es gibt Tests ohne Ziffer, ohne Großbuchstabe und ohne beides. Zwei Passwörter haben Ziffer und Großbuchstaben nur am Anfang oder Ende, damit die Schleife bis zum letzten Zeichen laufen muss.
- **Benutzername leer oder null:** Beide Fälle werden akzeptiert.
- **Benutzername im Passwort:** wird abgelehnt, auch wenn die Groß- und Kleinschreibung abweicht. Das prüft beide `toLowerCase`-Aufrufe einzeln.
- **Benutzername nicht im Passwort:** wird akzeptiert.

Die Datei liegt unter `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Die `pom.xml` brauchte ich nicht zu ändern.
