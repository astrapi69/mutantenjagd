Die Pipeline meldet 14 von 15 Mutanten getötet (93 %). Die Suite ist grün, einen Test habe ich bewusst deaktiviert. Der eine überlebende Mutant war so erwartet: `PasswordPolicy.accepts`, Zeile 10, „changed conditional boundary“ (`< 11` zu `<= 11`).

Ich schreibe dafür keinen weiteren Test. Der Mutant lässt sich nur mit einem Test töten, der ein elfstelliges Passwort als akzeptiert erwartet. Das widerspräche der Beschreibung („mindestens zwölf Zeichen“) und übernähme den Fehler im Code als Soll. Das hast du ausgeschlossen.

**Was du tun musst:**
1. Ändere in `PasswordPolicy.java` Zeile 10 `< 11` zu `< 12`.
2. Entferne `@Disabled` von `rejectsPasswordWithElevenCharacters`.

Danach sollten der Grenztest für elf Zeichen und der für genau zwölf Zeichen (`acceptsPasswordWithExactlyTwelveCharacters`) die Grenze festnageln. Beide Mutanten an dieser Stelle (`<= 12` und `< 11`) sollten dann sterben. Das ist eine Erwartung, gemessen ist es nicht. Wenn du mir den Bericht danach schickst, prüfe ich es.

Die anderen 14 Mutanten sind getötet. Vier Tests haben dabei eine Erwartung aus dem Code und tragen `@Tag("ist-verhalten")`:
- Ein `null`-Passwort wird abgelehnt.
- Ein `null`-Benutzername wird akzeptiert.
- Ein leerer Benutzername wird akzeptiert.
- Der Vergleich mit dem Benutzernamen ignoriert die Groß- und Kleinschreibung. Dazu gibt es zwei Tests, einen für das Passwort und einen für den Benutzernamen.
