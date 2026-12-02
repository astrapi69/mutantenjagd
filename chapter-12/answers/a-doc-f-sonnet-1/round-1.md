Ich habe `PasswordPolicyTest` mit 15 Tests angelegt und einen Fehler in `PasswordPolicy` korrigiert. Ausgeführt habe ich nichts, ob alle Mutanten sterben, zeigt erst der PIT-Bericht der Pipeline.

**Fehler im Code:** Das Javadoc verlangt mindestens 12 Zeichen, der Code prüfte aber `length() < 11` und ließ damit 11 Zeichen durch. Ich habe die Prüfung auf `< 12` geändert, weil ich das Javadoc als Soll genommen habe. Wenn tatsächlich 11 gelten soll, ändere die Prüfung zurück und passe die beiden Längentests an.

**Was die Tests abdecken:**
- **Länge:** `null`, genau 11 Zeichen (abgelehnt), genau 12 (angenommen) und ein langes Passwort.
- **Ziffer und Großbuchstabe:**
  - Es fehlt jeweils eines von beiden.
  - Beide stehen erst am Ende. Das deckt die Schleifengrenzen ab.
  - Nur eines von beiden steht am Ende. Das unterscheidet `||` von `&&`.
- **Benutzername:**
  - `null` und leer werden akzeptiert.
  - Ein enthaltener Name wird abgelehnt.
  - Der Vergleich ignoriert die Groß-/Kleinschreibung, sowohl beim Passwort als auch beim Namen.
  - Ein nicht enthaltener Name wird akzeptiert.

Schicke mir nach dem Lauf den Bericht, falls Mutanten überleben.
