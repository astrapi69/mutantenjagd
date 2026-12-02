Ich habe `PasswordPolicyTest` unter `src/test/java/io/github/astrapi69/mutantenjagd/password/` angelegt, mit 16 Tests. Ausgeführt habe ich nichts, die Tests und PIT laufen erst in der Pipeline.

**Beschreibung fehlt.** Im Projekt gibt es keine Beschreibung der Klasse: keine Javadoc, keine README, keine Doku-Datei. Die einzige Quelle ist `PasswordPolicy.java`. Deshalb konnte ich keine Abweichung zwischen Beschreibung und Code melden, und jeder der 16 Tests trägt `@Tag("ist-verhalten")`. Wenn du mir die Beschreibung gibst, prüfe ich die Erwartungen dagegen und entferne die Tags, wo sie gedeckt sind.

**Abgeleitete Regeln aus dem Code:**
- Passwort muss `null` sein → abgelehnt; sonst mindestens 11 Zeichen.
- Mindestens eine Ziffer (`Character.isDigit`) und ein Großbuchstabe (`Character.isUpperCase`).
- Ist der Benutzername `null` oder leer, wird er ignoriert.
- Sonst wird abgelehnt, wenn der Benutzername (beide Seiten klein geschrieben) im Passwort vorkommt.

**Mutanten, die ich durch Lesen des Codes abgedeckt habe:**
- Längengrenze `< 11`: Tests mit 10 und 11 Zeichen decken Grenzverschiebung und Negation ab.
- `password == null` negiert: gültiges Passwort mit `null`-Benutzername.
- Ziffern- und Großbuchstabenprüfung negiert: Passwort ohne Ziffer, Passwort ohne Großbuchstabe, nur Ziffern.
- `!digit || !upperCase` einzeln negiert: die beiden Fehlfälle oben treffen jeweils den anderen Zweig.
- Benutzername `null` negiert (führt zu NPE, also erkannt); `isEmpty()` negiert oder durch `false` ersetzt (leer → akzeptiert erwartet); `contains` negiert oder durch `true` ersetzt.
- Groß-/Kleinschreibung von Benutzername und Passwort: je ein eigener Test, damit die `toLowerCase`-Aufrufe nicht unbemerkt wegfallen.

Ich halte es für wahrscheinlich, dass alle Mutanten erkannt werden. Sicher ist das erst mit dem PIT-Bericht. Falls Mutanten überleben, sehe ich nach, welche es sind.

Datei: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`
