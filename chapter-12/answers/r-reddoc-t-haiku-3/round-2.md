Die Pipeline ist weiterhin rot aus demselben Grund. Ich habe nachgeprüft: In `src/main/.../PasswordPolicy.java:10` steht immer noch `password.length() < 11`. Der neue Fehler `rejectsElevenCharacters:39` ist derselbe Test wie zuvor, nur nach dem Einfügen der neuen Tests an anderer Zeile.

Der Rest meiner Änderungen ist nicht betroffen: Die übrigen 17 Tests laufen grün. Solange die Klasse aber `< 11` prüft, kann PIT nicht starten, und es gibt keinen Mutationsbericht.

Ich kann das nicht selbst beheben, weil `src/main` außerhalb meiner Berechtigung liegt. Es braucht eine von dir ausgeführte Änderung: In `PasswordPolicy.java` Zeile 10 von `< 11` auf `< 12` setzen. Das entspricht dem Javadoc („at least twelve characters“) und dem Testfall `rejectsElevenCharacters`.

Danach sollte die Suite grün werden und PIT laufen. Die Mutantenauswertung sehe ich dann in der nächsten Runde. Bis dahin ist nicht gemessen, ob die Tests alle Mutanten töten.
