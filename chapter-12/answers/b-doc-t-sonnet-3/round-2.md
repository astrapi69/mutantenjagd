Ich habe den Test `rejectsPasswordWithElevenCharacters` mit `@Disabled` deaktiviert. Seine Erwartung (elf Zeichen werden abgelehnt) bleibt unverändert und stammt aus der Beschreibung. Ich habe den Test nicht an den Code angepasst. Gelaufen ist noch nichts, das zeigt erst der nächste Pipeline-Bericht.

- **Warum deaktiviert:** Du hattest gesagt, rote Tests dürfen bleiben. PIT bricht bei einem roten Test aber komplett ab und liefert gar keinen Bericht. `@Disabled` ist der einzige Weg, den ich unter `src/test/java` habe. Das Deaktivieren steht mit Begründung direkt im Test.
- **Die Abweichung bleibt bestehen:** `PasswordPolicy.java` Zeile 10 prüft `< 11`, die Beschreibung verlangt mindestens zwölf Zeichen. Das muss im Code auf `< 12` geändert werden. Danach entfernst du `@Disabled`, und der Test wird grün.
- **Folge für PIT:** Der Mutant an der Längengrenze (`< 11` zu `<= 11`) bleibt mit hoher Wahrscheinlichkeit am Leben. Ihn würde nur ein Test töten, der elf Zeichen als akzeptiert erwartet. Das widerspräche der Beschreibung, deshalb schreibe ich diesen Test nicht. Die 100 Prozent sind erst nach der Korrektur im Code erreichbar.

Im nächsten Bericht prüfe ich, ob außer diesem Grenzmutanten noch andere überleben.
