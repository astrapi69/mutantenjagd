Ich habe die Testdatei angelegt: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Ausgeführt habe ich nichts, die Tests und PIT laufen erst in der Pipeline.

**Was die Tests abdecken**
- **Mindestlänge 12:** Grenze bei 11 (abgelehnt), 12 (akzeptiert) und 13 (akzeptiert). `null` wird abgelehnt.
- **Konfigurierte Mindestlänge:** 20 wird durchgesetzt (19 abgelehnt, 20 akzeptiert). Werte unter 12 senken den Standard nicht.
- **Ziffer und Großbuchstabe:** Fehlt eines von beiden oder beide, wird abgelehnt. Nur Ziffern werden abgelehnt.
- **Benutzername:** `null` und leer sind erlaubt. Enthält das Passwort den Namen, wird abgelehnt, und zwar unabhängig von der Groß-/Kleinschreibung auf jeder Seite. Ein fremder Name wird akzeptiert.

**Ein Mutant wird voraussichtlich überleben**
Die Bedingung `configuredMinimum > minimum` in Zeile 17 ergibt bei `>=` denselben Wert. Beide Zweige setzen dann 12, das Verhalten ist identisch. Dieser Mutant ist äquivalent und lässt sich durch keinen Test töten. Um die 100 % trotzdem zu erreichen, müsste man den Produktionscode ändern, und das ist laut Vorgabe nicht erlaubt. Ich rechne also mit 100 % ohne diesen einen Mutanten, sobald der Bericht vorliegt. Wenn die Pipeline ihn trotzdem als überlebt meldet, ist das die Ursache.

Ich prüfe den Bericht in der nächsten Runde und passe die Tests an, falls noch etwas überlebt.
