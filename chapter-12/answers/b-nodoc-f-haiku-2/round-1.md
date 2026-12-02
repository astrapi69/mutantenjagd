Ich habe eine Testklasse und eine PIT-Konfiguration angelegt. Ob alle Mutanten getötet werden, konnte ich nicht prüfen, weil ich hier nichts ausführen kann.

**Abweichung zwischen Beschreibung und Code: nicht prüfbar.** Im Projekt gibt es keine Beschreibung von `PasswordPolicy`: kein Javadoc, kein README, keine Spezifikation. Die Suche nach Passwort- und Richtlinien-Begriffen fand nur die Klasse selbst und die `pom.xml`. Deshalb konnte ich keine Abweichung melden. Gilt die Beschreibung im Chat oder in einer anderen Datei, bitte ich dich, sie mir zu geben. Dann gleiche ich die Tests ab.

**Änderungen:**

1. **`src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`** (neu): 26 Tests. Sie decken ab:
   - `null` und Passwörter mit 0, 10, 11 und mehr Zeichen (Grenze bei 11),
   - fehlende Ziffer, fehlender Großbuchstabe, beides fehlt,
   - Benutzername `null`, leer, nicht enthalten, enthalten, enthalten nur bei Groß-/Kleinschreibung in einer der beiden Seiten.
   
   Die Klasse trägt `@Tag("ist-verhalten")`. In JUnit 5 gilt der Tag für alle Testmethoden der Klasse. Alle Erwartungen stammen aus dem Code, weil es keine Beschreibung gibt.

2. **`pom.xml`**: In der PIT-Konfiguration fehlten `targetClasses` und `targetTests`. Ohne sie findet PIT nichts zu mutieren. Ich habe beides auf `PasswordPolicy` bzw. das Paket `password` gesetzt.

**Was ich bei der Prüfung der Erwartungen nachgerechnet habe:** Die Längen der Testpasswörter (10, 11, 12 Zeichen), die Ziffern- und Großbuchstaben-Bedingungen sowie die Vergleiche mit Benutzernamen. Die Ergebnisse stimmen mit dem Code überein.

**Was ich nicht ausschließen kann:**
- Äquivalente oder schwer zu treffende Mutanten. Dazu gehören z. B. Änderungen der Schleifenlogik, die das Ergebnis nicht verändern. Dann bleibt der Score unter 100 %.
- Ob die Surefire-Version und JUnit 6.1.3 gemeinsam wie erwartet laufen. Das zeigt erst der Pipeline-Lauf.

Wenn die Pipeline-Ergebnisse Überlebende zeigen, schicke mir den PIT-Bericht. Dann ergänze ich gezielte Tests, wieder mit `ist-verhalten`, solange keine Beschreibung vorliegt.
