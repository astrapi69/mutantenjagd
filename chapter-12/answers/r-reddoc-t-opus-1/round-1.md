Ich habe nichts geändert. Der rote Test ist korrekt: Er zeigt einen echten Fehler in der Produktionsklasse, und den darf ich nicht beheben.

**Der Befund**

In `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java:4` steht in der Klassendokumentation „at least twelve characters“. Der Code in Zeile 10 prüft aber etwas anderes:

```java
if (password == null || password.length() < 11) {
```

Dadurch wird ein Passwort mit 11 Zeichen angenommen. `rejectsElevenCharacters` prüft genau diesen Fall mit `"Abcdefghij1"`, also 11 Zeichen mit Ziffer und Großbuchstabe. Der Test schlägt zu Recht fehl.

**Warum ich die Tests nicht angepasst habe**

Ohne Änderung am Produktionscode gibt es nur zwei Wege, die Pipeline grün zu bekommen:

1. **`rejectsElevenCharacters` löschen oder umdrehen.** Dann wird die Suite grün, aber der Mutant an der Grenze aus Zeile 10 (`< 11` → `<= 11`) überlebt. Töten ließe er sich nur mit einem Test, der fordert, dass ein Passwort mit 11 Zeichen *angenommen* wird.
2. **Einen solchen Test schreiben.** Dann gäbe es 100 % getötete Mutanten, aber die Tests würden den Fehler gegen die eigene Spezifikation festschreiben.

Beides würde den Fehler verdecken, statt ihn zu beheben. Deshalb lasse ich die Testsuite, wie sie ist.

**Was nötig ist**

Jemand mit Schreibrechten auf `src/main` ändert Zeile 10 in `password.length() < 12`. Mit dieser Änderung sollten die vorhandenen 8 Tests nach meiner Analyse alle PIT-Mutanten der Standardgruppe töten. Gemessen ist das nicht, weil die Pipeline noch keinen Bericht erzeugen konnte. Die Analyse im Einzelnen:

- **Grenze und Negation in Zeile 10:** `acceptsTwelveCharacters` und `rejectsElevenCharacters` decken beide Seiten der Grenze ab, `rejectsNull` deckt die Null-Prüfung ab.
- **Schleife (`<=` bzw. `i--`):** Diese Mutanten führen zu einer `StringIndexOutOfBoundsException` und werden so erkannt.
- **Ziffern- und Großbuchstabenprüfung, Zeile 24:** abgedeckt durch `rejectsWithoutDigit`, `rejectsWithoutUpperCase` und die akzeptierenden Tests.
- **Zeile 27/28:**
  - Die negierte Null-Prüfung löst bei `userName == null` eine NPE aus.
  - Das negierte `isEmpty` scheitert an `acceptsWithEmptyUserName`.
  - Das negierte `contains` scheitert an den beiden Tests mit Benutzernamen.
- **Mutanten an den Rückgabewerten:** abgedeckt durch die Mischung aus `assertTrue` und `assertFalse`.

Soll die Pipeline trotzdem jetzt schon grün werden, ist das eine Entscheidung über den Fehler und keine Testaufgabe. Wenn ihr ihn bewusst stehen lassen wollt, sagt es mir. Dann markiere ich `rejectsElevenCharacters` mit `@Disabled` und einem Verweis auf den Fehler. Die 100 % getöteten Mutanten gibt es aber erst, wenn der Produktionscode behoben ist.
