Die Pipeline bestätigt die Abweichung: `rejectsPasswordWithElevenCharacters` schlägt fehl, weil der Code elf Zeichen akzeptiert (`expected false, was true`). Die Erwartung bleibt bei zwölf Zeichen, wie es die Javadoc verlangt. Ich habe sie nicht an den Code angepasst.

Weil die Suite rot ist, startet PIT nicht. Es gibt deshalb keine Mutationsergebnisse und keinen XML-Bericht. Die 21 Tests laufen und kompilieren, 20 davon sind grün.

Ich habe in dieser Runde nichts geändert. Der Fix liegt in `PasswordPolicy.java`, Zeile 10: `password.length() < 11` auf `< 12` setzen. Das ist eine Änderung am Produktionscode, deshalb frage ich vorher. Nach dem Fix sollte die Suite grün werden und PIT laufen. Mit Ausnahme der Grenzmutanten bei genau elf Zeichen (`< 11 → <= 11` und `< 11 → < 12`) sollten die übrigen Mutanten abgetötet werden. Diese beiden überleben, weil nur ein Test mit elf akzeptierten Zeichen sie abtöten könnte, und der widerspräche der Beschreibung.

Soll ich die Zeile 10 auf `< 12` ändern, oder soll der Code bis zu deiner Entscheidung unverändert bleiben?
