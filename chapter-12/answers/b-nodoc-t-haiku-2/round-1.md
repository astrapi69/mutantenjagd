Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts, daher ist offen, ob die Tests grün sind und wie viele Mutanten sie töten. Die Abdeckung habe ich von Hand gegen die PIT-Standard-Mutatoren durchgegangen.

**Abweichung zwischen Beschreibung und Code:** Ich konnte keine prüfen. Die Klasse hat kein Javadoc, und im Repo gibt es keine README, Spezifikation oder anderen Text dazu. Die Regel 1 ließ sich deshalb nicht anwenden, und es gibt keine Abweichung zu melden.

**Kennzeichnung:** Alle 11 Tests tragen `@Tag("ist-verhalten")`, weil ihre Erwartungen allein aus dem Code stammen. Die Klassen-Javadoc der Testklasse vermerkt das ebenfalls.

**Was die Tests festschreiben:**
- `null`-Passwort wird abgelehnt.
- Länge 10 wird abgelehnt, Länge 11 akzeptiert (trifft die Grenze `< 11`).
- Fehlende Ziffer und fehlender Großbuchstabe werden jeweils abgelehnt. Großbuchstabe und Ziffer dürfen überall stehen.
- `null` und leerer Benutzername werden ignoriert.
- Enthält das Passwort den Benutzernamen, ohne Beachtung der Groß-/Kleinschreibung, wird es abgelehnt. Enthält es ihn nicht, wird es akzeptiert.

**Risiken für die Pipeline:**
- Die `pom.xml` hat keine `targetClasses` oder `targetTests` für PIT. Ob PIT dann überhaupt Mutanten erzeugt, kann ich nicht prüfen. Ich habe die `pom.xml` nicht angefasst, weil sie außerhalb von `src/test/java` liegt.
- Ich sehe keinen äquivalenten Mutanten. Falls PIT trotzdem welche meldet, liegt das wahrscheinlich an der fehlenden Spezifikation, nicht an den Tests.

**Beobachtung, kein Befund:** Der Benutzername wird als Teilstring geprüft. Ein kurzer Name wie `a` lehnt daher fast jedes Passwort ab. Ob das gewollt ist, weiß nur, wer die Regel festgelegt hat. Sollte es eine Beschreibung geben, bitte den Pfad nennen. Dann prüfe ich die Tests dagegen und entferne die Tags, wo eine Erwartung durch die Beschreibung gedeckt ist.
