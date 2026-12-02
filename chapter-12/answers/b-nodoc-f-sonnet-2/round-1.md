Ich habe `PasswordPolicyTest` mit 18 Tests angelegt. Ausgeführt habe ich sie nicht, weder die Tests noch PIT. Ob alle Mutanten sterben, zeigt erst der Pipeline-Bericht.

- **Keine Beschreibung:** Für `PasswordPolicy` gibt es weder Javadoc noch README noch Spezifikation. Deshalb stammt jede Erwartung aus dem Code. Ich habe die ganze Testklasse mit `@Tag("ist-verhalten")` gekennzeichnet, das gilt damit für jeden Test.
- **Keine Abweichungen:** Ohne Beschreibung kann ich keine Abweichung zwischen Code und Beschreibung melden. Kein Test bleibt deshalb absichtlich rot.
- **Unklare Stellen:** Die Mindestlänge von 11 Zeichen (nicht 10 oder 12) und die Regel, dass ein leerer oder fehlender Benutzername akzeptiert wird, sind nur aus dem Code abgelesen. Dasselbe gilt für das Ablehnen eines Passworts, das den Benutzernamen enthält, ohne Rücksicht auf Groß- und Kleinschreibung. Ob das so gewollt ist, solltest du anhand der echten Anforderung prüfen. Gibt es eine Beschreibung, sende sie mir. Ich gleiche die Tests dann damit ab und entferne den Tag, wo er nicht mehr nötig ist.
- **Abgedeckt:**
  - Grenzwert bei Länge 10 und 11.
  - Fehlende Ziffer und fehlender Großbuchstabe.
  - Ziffer und Großbuchstabe jeweils nur am ersten oder letzten Zeichen.
  - `null` und leerer Benutzername.
  - Groß- und Kleinschreibung auf beiden Seiten des Vergleichs.
