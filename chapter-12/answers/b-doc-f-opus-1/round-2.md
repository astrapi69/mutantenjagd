Der Bericht bestätigt, was ich nach Runde 1 angekündigt hatte: Von 18 Tests ist genau einer rot, nämlich der für die Abweichung bei der Mindestlänge. Deshalb ist PIT abgebrochen und hat keine Mutanten gemessen.

**Der Test:** `rejectsElevenCharacters` erwartet `false`, bekommt aber `true`. Die Klassenbeschreibung verlangt „at least twelve characters“. Der Code in `PasswordPolicy.java:10` lehnt aber erst unter 11 Zeichen ab, weil dort `< 11` steht. Ein Passwort mit 11 Zeichen kommt also durch.

**Warum ich diese Runde nichts geändert habe:** Am Ziel vorbei kommt man nur auf einem von drei Wegen:

1. **Den Code an die Beschreibung anpassen** (`< 11` → `< 12`). Dann ist die Suite nach meiner Prüfung grün, und PIT kann messen. Damit ändert sich aber das Verhalten des Produkts: Passwörter mit 11 Zeichen, die heute durchgehen, würden abgelehnt. Diesen Fehler zu beheben ist eine fachliche Entscheidung, keine Testarbeit. Ich nehme sie dir nicht ab, nur damit die Quote stimmt.
2. **Die Beschreibung an den Code anpassen** („at least eleven characters“). Dann ist der Code richtig, und ich ändere den Test nach der neuen Beschreibung. Auch das musst du entscheiden, denn es legt fest, was gilt.
3. **Den Test abschalten oder seine Erwartung auf `true` drehen.** Das schließe ich aus. Es wäre genau die Anpassung an den Code, die deine erste Regel verbietet.

**Was du entscheiden musst:** Gelten 12 Zeichen, korrigiere ich in der nächsten Runde den Code. Gelten 11, ändere ich die Beschreibung und den Test. Erst danach misst PIT. Ob dann wirklich 100 Prozent herauskommen, sehen wir im nächsten Bericht.
