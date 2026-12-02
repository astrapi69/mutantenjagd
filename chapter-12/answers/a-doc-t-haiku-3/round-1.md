Die Testklasse liegt unter `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Ich habe nichts anderes angefasst. Ausführen konnte ich nichts, deshalb habe ich die Testfälle und die Mutanten nur durchgedacht.

**Was die Tests abdecken**

- **Längenprüfung** (`length() < 11`): Länge 10 wird abgelehnt, 11 und 12 werden akzeptiert. Das tötet Varianten wie `<= 11`, `< 10` und `< 12`. `null` und `""` sind ebenfalls getestet.
- **Ziffern-Schleife**: Eine Ziffer nur an der letzten Position und nur an einer ungeraden Position wird gefunden. Das tötet `i < length - 1` und `i += 2`.
- **Großbuchstaben-Schleife**: Dasselbe Muster, einmal nur an der letzten und einmal nur an einer ungeraden Position.
- **Kombinierte Regel** (`!digit || !upperCase`): Nur Ziffer, nur Großbuchstabe und keines von beiden werden abgelehnt. Das tötet die `&&`-Variante und die negierten Bedingungen.
- **Benutzername**: `null`, `""`, nicht enthalten, enthalten in gleicher Schreibweise, enthalten gegen Großschreibung im Passwort und Großschreibung im Benutzernamen gegen Kleinschreibung im Passwort. Das tötet das Entfernen von `isEmpty()`, `toLowerCase()` auf beiden Seiten, das Negieren von `contains` und den `null`-Check.
- **Rückgabewerte**: Beide Ergebnisse von `accepts` werden in mehreren Fällen geprüft, damit konstante `true`/`false`-Mutanten auffallen.

**Hinweis zur Abweichung**

Das Javadoc verlangt „at least twelve characters“, der Code prüft aber `< 11`. Ich habe die Tests auf das tatsächliche Verhalten ausgerichtet, also Länge 11 wird akzeptiert. Falls 12 die gewollte Regel ist, muss entweder der Code (`< 12`) oder das Javadoc korrigiert werden. Dann müssten auch die Grenztests angepasst werden. Das entscheidest du, ich habe am Produktivcode nichts geändert.

Ich warte auf den PIT-Bericht aus der Pipeline. Falls dort noch Mutanten überleben, sollte der Bericht die betroffenen Zeilen nennen, dann ergänze ich die Tests gezielt.
