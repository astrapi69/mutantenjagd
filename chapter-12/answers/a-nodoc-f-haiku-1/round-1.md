Ich habe eine neue Testklasse angelegt: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Die Klasse `PasswordPolicy` selbst habe ich nicht verändert. Ausgeführt habe ich nichts, deshalb ist die Mutationsbewertung noch nicht gemessen.

Die Tests sind in fünf Gruppen gegliedert:

- **Passwortlänge:** `null` und leer werden abgelehnt. Länge 10 wird abgelehnt, Länge 11 akzeptiert. Das trifft die Grenze `< 11`.
- **Zeichenregeln:** Fehlende Ziffer, fehlender Großbuchstabe oder beides wird abgelehnt. Großbuchstabe am Ende, Ziffer am Ende und Ziffer in der Mitte werden erkannt. Das deckt die Schleifenenden und die `||`-Verknüpfung ab.
- **Benutzername:** `null` und leer werden ignoriert. Ein nicht enthaltener oder nur teilweise passender Name wird akzeptiert. Ein enthaltener Name wird abgelehnt, am Anfang wie am Ende des Passworts. Die Groß-/Kleinschreibung wird auf beiden Seiten geprüft. Dafür sind `toLowerCase`-Entfernungen gedacht.
- Dazu kommen Fälle, in denen nur der Benutzername die Ablehnung auslöst, obwohl Länge und Zeichen stimmen.

Bei der Durchsicht habe ich zwei Testnamen korrigiert, die nicht zum Testinhalt passten. Der Testfall `Secure-Pass-alice` fiel wegen fehlender Ziffer ab, jetzt steht eine Ziffer darin. `Abcdefghij1-alice` prüft nur den Benutzername, der Test wurde entsprechend umbenannt.

Ich habe die Tests nicht kompiliert. Ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht aus der Pipeline. Erwartet sind bei den typischen Mutatoren (Negation, Grenzverschiebung, konstante Rückgabewerte, Schleifenenden, `toLowerCase`-Entfernung) keine Überlebenden. Falls PIT doch einen Mutanten übrig lässt, kann ich anhand des Berichts gezielt einen Testfall nachziehen.
