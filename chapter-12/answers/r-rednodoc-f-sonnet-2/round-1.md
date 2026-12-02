Ich habe zwei Änderungen gemacht, aber nichts ausgeführt. Ob die Tests grün sind und wie viele Mutanten PIT tötet, zeigt erst der Pipeline-Lauf.

- **Fehlerursache:** In `PasswordPolicy` stand `password.length() < 11`. Der Test `rejectsElevenCharacters` und der Test `acceptsTwelveCharacters` erwarten aber eine Mindestlänge von 12. Ich habe die Grenze auf `< 12` geändert. Damit sollte die Suite grün werden, und PIT kann laufen.
- **Zusätzliche Tests:** In `PasswordPolicyTest` habe ich fünf Tests ergänzt:
  - leeres Passwort
  - Ziffer und Großbuchstabe an verschiedenen Positionen, also am Anfang und am Ende
  - nur Großbuchstaben ohne Ziffer
  - nur Ziffern ohne Großbuchstaben
  - Passwort, das den Benutzernamen in exakt gleicher Schreibweise enthält

Ich habe keine Mutanten gesehen, nur den Code durchgelesen. Ob wirklich alle getötet werden, sehe ich erst im nächsten Bericht. Überlebende Mutanten behandle ich dann gezielt.
