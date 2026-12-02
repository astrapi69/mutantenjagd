Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` mit 17 Tests angelegt. Ausgeführt habe ich nichts, ob alle Mutanten sterben, zeigt erst der PIT-Bericht der Pipeline.

- **Beschreibung fehlt:** Im Projekt gibt es nur `PasswordPolicy.java` und die `pom.xml`, also weder Javadoc noch ein anderes Dokument zur Klasse. Jede Erwartung habe ich deshalb aus dem Code gelesen. Die ganze Testklasse trägt `@Tag("ist-verhalten")`.
- **Keine Abweichung gemeldet:** Ohne Beschreibung kann ich keine Abweichung zwischen Code und Beschreibung feststellen. Auffällig ist die Mindestlänge von 11 Zeichen. 10 oder 12 wären üblicher. Ich weiß nicht, ob das Absicht ist. Die Tests halten diese Grenze fest: 10 Zeichen werden abgelehnt, 11 angenommen. Falls die Grenze falsch ist, sag mir, was die Beschreibung verlangt, dann ändere ich die Tests.
- **Was die Tests prüfen:**
  - `null` und leeres Passwort werden abgelehnt.
  - Die Längengrenze wird bei 10 und 11 Zeichen geprüft.
  - Es wird abgelehnt, wenn die Ziffer, der Großbuchstabe oder beides fehlt.
  - Ziffer und Großbuchstabe werden am Anfang und am Ende gefunden.
  - Ein `null`- oder leerer Benutzername wird akzeptiert.
  - Enthält das Passwort den Benutzernamen, wird es abgelehnt. Das gilt auch bei abweichender Groß- und Kleinschreibung, in beide Richtungen.
