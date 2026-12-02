Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Sonst habe ich nichts verändert. Ich konnte nichts ausführen, daher sind Tests und PIT ungemessen. Der Bericht aus der Pipeline zeigt, ob alle Mutanten getötet werden.

Die Tests decken diese Mutationsstellen ab:

- **Zeile 6 (Null und Länge):** `null` wird abgelehnt, Länge 10 wird abgelehnt, Länge 11 wird akzeptiert. Das fängt Negation, Grenzwert-Verschiebung und `||`→`&&`.
- **Schleife (Zeile 11):** Ziffer nur am ersten bzw. letzten Zeichen und Großbuchstabe nur am letzten Zeichen. Das fängt Off-by-one-Mutanten wie `i < length - 1` und `i++`/`i--`.
- **Zeilen 13–17:** Passwörter ohne Ziffer, ohne Großbuchstaben oder mit beidem fehlend. Das fängt Negation und das Ersetzen von `isDigit`/`isUpperCase` durch Konstanten.
- **Zeile 20:** Alle vier Kombinationen von Ziffer und Großbuchstaben. Das fängt `||`→`&&` und Negation der Bedingung.
- **Zeilen 23–24 (Benutzername):** `null`, leer, nicht enthalten, enthalten, und Groß-/Kleinschreibung in beide Richtungen. Das fängt das Entfernen von `toLowerCase()` auf beiden Seiten und die Negation von `isEmpty`/`contains`.

Ich habe die erwarteten Ergebnisse von Hand gegen die Klasse geprüft. Ob die Tests kompilieren und alle Mutanten töten, zeigt erst der Lauf in der Pipeline.
