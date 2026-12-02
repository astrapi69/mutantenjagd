Ich habe eine Testklasse angelegt und einen Fehler in `PasswordPolicy` korrigiert. Ausgeführt habe ich nichts, ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht der Pipeline.

**Fehler im Code:** Die Klassendokumentation verlangt mindestens zwölf Zeichen, geprüft wurde aber `length() < 11`. Ein Passwort mit elf Zeichen wurde also akzeptiert. Ich habe die Grenze auf `< 12` gesetzt. Hätte ich sie bei 11 belassen, hätte ich mit einem Test genau dieses Fehlverhalten festschreiben müssen.

**Tests:** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` enthält 14 Tests. Sie decken diese Fälle ab:
- **Null und Länge:** Null-Passwort, leeres Passwort, genau 11 Zeichen (abgelehnt) und genau 12 Zeichen (akzeptiert).
- **Ziffer und Großbuchstabe:** Es fehlt die Ziffer, der Großbuchstabe oder beides. Ein weiterer Test hat beide erst am Ende des Passworts.
- **Benutzername:** `null`, leer, enthalten und nicht enthalten.
- **Groß-/Kleinschreibung:** Je ein Test für Abweichungen im Passwort und im Benutzernamen. Damit fallen Mutanten, die eines der beiden `toLowerCase()` entfernen.

Falls der Bericht überlebende Mutanten zeigt, schicke ich in der nächsten Runde gezielte Nachbesserungen.
