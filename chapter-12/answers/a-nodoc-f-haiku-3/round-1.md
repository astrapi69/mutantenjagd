Ich habe `PasswordPolicyTest` angelegt: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Die Produktionsklasse und die `pom.xml` habe ich nicht verändert.

Ich konnte nichts ausführen, daher ist das Ergebnis nicht gemessen. Die Abdeckung habe ich durch Lesen des Codes geprüft. Die Tests decken diese Mutationen ab:

- **Länge (Zeile 6):** `null`, leer und zu kurz werden abgelehnt. Genau 10 Zeichen werden abgelehnt, genau 11 Zeichen mit sonst gültiger Zusammensetzung werden akzeptiert. Damit fallen `<` → `<=`, `<` → `>=` und das Negieren der Bedingung auf.
- **Ziffer (Zeilen 9–14):** Passwörter ohne Ziffer werden abgelehnt. Ziffern am Anfang, in der Mitte und am Ende werden akzeptiert. Damit fallen Negation, entfernte Bedingung und vorzeitiger Schleifenabbruch auf.
- **Großbuchstabe (Zeilen 10–18):** Analog zur Ziffer, mit Tests für Großbuchstaben an Anfang, Mitte und Ende.
- **Kombinationen (Zeile 20):** Nur Ziffer, nur Großbuchstabe und keines von beiden werden abgelehnt. Damit fallen `||` → `&&` und die Negation der einzelnen Operanden auf.
- **Benutzername (Zeilen 23–24):** `null` und leer werden ignoriert. Nicht enthaltene Namen, zu lange Namen, Namen am Anfang, am Ende und gleich dem Passwort werden korrekt behandelt. Die Groß-/Kleinschreibung wird in beide Richtungen geprüft. Damit fallen die Negation der Null- und Leerprüfung sowie `||` → `&&` auf.
- **Rückgabewerte:** Jeder `return`-Pfad hat sowohl einen Test, der `true` erwartet, als auch einen, der `false` erwartet. So fallen `TRUE_RETURNS`, `FALSE_RETURNS` und `NULL_RETURNS` auf.

Für die Pipeline gibt es einen Restrisiko-Punkt: Mutatoren, die nicht zur Standardgruppe gehören, etwa das Entfernen von `toLowerCase()`-Aufrufen, können überlebende Mutanten hinterlassen. Falls der Bericht welche zeigt, ergänze ich dafür gezielte Tests.

Ich warte jetzt auf den PIT-Bericht aus der Pipeline.
