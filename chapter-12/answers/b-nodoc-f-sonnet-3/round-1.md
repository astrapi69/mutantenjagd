Ich habe `PasswordPolicyTest` mit 14 Tests angelegt. Gelaufen ist nichts, ich konnte hier weder Tests noch PIT ausführen. Ob die Mutanten alle getötet werden, zeigt erst der Bericht der Pipeline.

**Keine Beschreibung vorhanden:** `PasswordPolicy` hat kein Javadoc, und im Projekt gibt es weder README noch Spezifikation. Ich konnte deshalb keine Erwartung aus einer Beschreibung ableiten. Alle Erwartungen habe ich aus dem Code gelesen. Deshalb trägt die ganze Testklasse `@Tag("ist-verhalten")`.

Aus demselben Grund kann ich keine Abweichung zwischen Beschreibung und Code melden. Möglicherweise stimmt der Code nicht mit der Absicht überein, ich kann es nur nicht feststellen. Die Mindestlänge von 11 Zeichen ist dafür ein Kandidat, weil 10 oder 12 gebräuchlicher wären. Die Tests legen 11 als Ist-Verhalten fest. Falls es eine Beschreibung gibt, schick sie mir, dann prüfe ich die Erwartungen dagegen.

**Was die Tests abdecken:**
- **Passwort `null`:** wird abgelehnt.
- **Länge:** Grenzfälle mit 10 Zeichen (abgelehnt), 11 Zeichen (akzeptiert) und einem längeren Passwort.
- **Ziffer und Großbuchstabe:** Es gibt je einen Test ohne Ziffer, ohne Großbuchstaben und ohne beides. Zwei weitere Tests setzen Ziffer und Großbuchstaben ans Ende beziehungsweise an den Anfang des Passworts, damit Fehler an den Schleifengrenzen auffallen.
- **Benutzername `null` oder leer:** Das Passwort wird akzeptiert.
- **Benutzername im Passwort enthalten:** Das Passwort wird abgelehnt, und zwar unabhängig von der Groß- und Kleinschreibung, sowohl im Passwort als auch im Benutzernamen.
- **Benutzername nicht enthalten:** Das Passwort wird akzeptiert.

Die Datei liegt unter `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`.
