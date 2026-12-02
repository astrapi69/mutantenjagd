Ich habe eine neue Testklasse mit 12 Tests angelegt: `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Ausgeführt ist noch nichts. Ob wirklich alle Mutanten getötet werden, zeigt erst der Bericht deiner Pipeline.

**Es gibt keine Beschreibung der Klasse.** Im Projekt liegen nur `pom.xml` und `PasswordPolicy.java`, ohne Javadoc, README oder Spezifikation. Deshalb habe ich jede Erwartung aus dem Code abgelesen und jeden einzelnen Test mit `@Tag("ist-verhalten")` gekennzeichnet. Die Tests halten fest, was der Code heute tut, nicht was er tun soll. Abweichungen zwischen Code und Beschreibung konnte ich mangels Beschreibung nicht prüfen. Daher melde ich auch keine.

**Was die Tests festhalten:**
- **Passwort `null`:** wird abgelehnt.
- **Länge:** 10 Zeichen werden abgelehnt, 11 angenommen. Diese Grenze tötet die Mutanten, die `< 11` verschieben.
- **Pflichtzeichen:** Ohne Ziffer oder ohne Großbuchstaben wird abgelehnt. Je ein Test hat beide Zeichen nur am Anfang bzw. nur am Ende, damit Mutanten an der Schleife auffallen.
- **Benutzername:** Ist er `null` oder leer, wird angenommen. Steckt er im Passwort, wird abgelehnt, auch bei anderer Groß-/Kleinschreibung. Steckt er nicht drin, wird angenommen.

Die `pom.xml` habe ich nicht geändert, weil PIT die Zielklassen von selbst über die `groupId` finden sollte.

Zwei Punkte im Ist-Verhalten sollte jemand fachlich bestätigen, bevor sie als gewollt gelten: die Mindestlänge von genau 11 Zeichen und dass ein leerer Benutzername jede Prüfung auf den Namen abschaltet. Wenn es irgendwo eine Spezifikation gibt, schick sie mir. Dann leite ich die Erwartungen daraus ab, entferne die Tags und melde, wo der Code davon abweicht.
