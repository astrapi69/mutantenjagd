Ich habe in `PasswordPolicy.java` die Längenprüfung von `< 11` auf `< 12` geändert. Ausgeführt habe ich nichts, weder Tests noch PIT.

- **Fehlschlagender Test:** `rejectsElevenCharacters` schlug fehl, weil die Klasse Passwörter mit elf Zeichen akzeptierte. Die Klassendokumentation verlangt aber mindestens zwölf. Mit der Korrektur sollte die Suite grün werden, und PIT sollte wieder laufen.
- **Mutanten:** Ich bin die Mutanten gedanklich durch und habe keinen gefunden, den die vorhandenen acht Tests nicht töten würden. Das betrifft die Längengrenze, die Null-Prüfung, die Ziffern- und Großbuchstabenprüfung, die Schleifengrenzen und den Benutzernamen-Vergleich ohne Beachtung der Groß- und Kleinschreibung. Das ist nur eine Einschätzung. Ob wirklich 100 Prozent erreicht sind, zeigt erst der PIT-Bericht.

Falls PIT einen überlebenden Mutanten meldet, ergänze ich in der nächsten Runde gezielt einen Test dafür.
