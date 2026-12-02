Die Pipeline ist unverändert rot, und der Grund liegt weiterhin außerhalb von `src/test/java`. In `PasswordPolicy.java:10` steht immer noch `password.length() < 11`. Ich habe die Datei geprüft, sie ist unverändert.

`rejectsElevenCharacters` (Zeile 29 jetzt, weil ich Tests ergänzt habe) erwartet `false` für `Abcdefghij1`, der Code liefert `true`. Der Test ist richtig, die Spezifikation in der Javadoc verlangt zwölf Zeichen. Den Test auf 11 Zeichen als gültig umzuschreiben, würde den Fehler festschreiben, das mache ich nicht.

Solange das nicht korrigiert ist, läuft PIT nicht, und ich kann die Mutanten-Abdeckung nicht messen. Ich kann in den Tests nichts weiter tun, ohne den Fehler zu verstecken.

**Nötige Änderung (außerhalb meines Bereichs):** In `src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java`, Zeile 10:

```java
if (password == null || password.length() < 12) {
```

Danach sollten alle 20 Tests grün sein. Dann kann PIT laufen. Wenn du die Änderung selbst machst, schick mir den nächsten Pipeline-Bericht, dann prüfe ich die überlebenden Mutanten. Soll ich dafür etwas vorbereiten, oder wirst du die Hauptcode-Zeile korrigieren?
