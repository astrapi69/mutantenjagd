Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ob alle Mutanten getötet werden, weiß ich nicht, denn ich konnte weder Tests noch PIT ausführen. Das zeigt erst der Pipeline-Bericht.

Die Tests decken diese Fälle ab:
- **Null-Passwort:** wird abgelehnt.
- **Länge:** 10 Zeichen werden abgelehnt, 11 und 12 angenommen.
- **Ziffer und Großbuchstabe:** Passwörter ohne Ziffer, ohne Großbuchstaben oder ohne beides werden abgelehnt. Die Zeichen stehen auch ganz vorn und ganz hinten, damit Mutanten an den Schleifengrenzen auffallen.
- **Benutzername `null` oder leer:** das Passwort wird nicht abgelehnt.
- **Benutzername im Passwort:** das Passwort wird abgelehnt, auch wenn Groß- und Kleinschreibung zwischen Passwort und Benutzername abweichen (beide Richtungen).
- **Anderer Benutzername:** das Passwort wird angenommen.

**Abweichung in `PasswordPolicy`:** Das Javadoc verlangt mindestens zwölf Zeichen, der Code prüft aber `length() < 11`. Passwörter mit 11 Zeichen werden also angenommen, und das ist wahrscheinlich ein Fehler. Um den Grenzwert-Mutanten (`<` zu `<=`) zu töten, muss ein Test die Länge 11 festlegen. Mein Test `passwordOfElevenCharactersIsAcceptedByCurrentImplementation` hält deshalb das aktuelle Verhalten fest und enthält einen Kommentar dazu.

Wenn die Klasse später auf 12 korrigiert wird, muss dieser Test umgedreht werden: 11 Zeichen werden dann abgelehnt, 12 angenommen. Die Klasse selbst durfte ich nicht ändern.
