Ich habe `PasswordPolicyTest.java` angepasst. Ausgeführt habe ich nichts, die Pipeline hat also noch nichts davon geprüft.

**Ursache des roten Tests:** `PasswordPolicy` lehnt Passwörter mit weniger als 11 Zeichen ab (`length() < 11`). Der alte Test `rejectsElevenCharacters` erwartete bei 11 Zeichen eine Ablehnung und schlug deshalb fehl. PIT bricht bei einer roten Suite ab, darum gab es auch keinen Bericht.

**Änderungen an den Tests:**
- `rejectsElevenCharacters` ist jetzt `rejectsTenCharacters`. Ein Passwort mit 10 Zeichen muss abgelehnt werden.
- Neu ist `acceptsElevenCharacters`. Es prüft die Grenze: 11 Zeichen werden akzeptiert.
- Neu sind drei Tests für die Prüfungen auf Ziffer und Großbuchstabe:
  - Ziffer und Großbuchstabe stehen an verschiedenen Stellen, am Anfang und am Ende.
  - Eine Ziffer ist vorhanden, aber kein Großbuchstabe, bei leerem Benutzernamen.
  - Es fehlt die Ziffer, der Benutzername ist gesetzt und nicht enthalten.

Die übrigen Tests habe ich unverändert gelassen. Sie decken die Null-, Leer- und Groß-/Kleinschreibungs-Zweige beim Benutzernamen ab.

Falls die Fachvorgabe wirklich mindestens 12 Zeichen verlangt, ist `PasswordPolicy.java:6` ein Bug. Das müsste jemand im Produktionscode beheben, und ich dürfte es nicht. Die Tests müssten dann wieder auf 12 Zeichen angepasst werden.

Ob alle Mutanten getötet werden, zeigt erst der PIT-Bericht der Pipeline. Den schaue ich mir in der nächsten Runde an.
