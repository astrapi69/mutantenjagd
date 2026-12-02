Der Bericht bestätigt die erwartete Abweichung, zeigt aber, dass PIT damit nicht laufen kann.

**Tests:** 13 ausgeführt, 12 grün, 1 rot. Der rote Test ist `rejectsPasswordWithElevenCharacters`, und zwar aus dem erwarteten Grund: Der Code akzeptiert elf Zeichen, die Beschreibung verlangt zwölf.

**PIT:** Wurde nicht ausgeführt. PIT bricht ab, bevor es Mutanten misst, weil die Baseline nicht grün ist. Deshalb gibt es weder einen Mutationsscore noch eine Liste überlebender Mutanten. Der fehlende XML-Bericht ist eine Folge davon.

**Konflikt:** Regel 1 erlaubt roten Tests, die Pipeline verlangt für PIT aber eine grüne Suite. Mit dem Elf-Zeichen-Test allein lässt sich die Messung also nicht erreichen. Ich habe nichts unternommen, um das zu umgehen:
- Den Test nicht in eine andere Klasse zu verschieben, weil PIT ihn über die Coverage-Phase trotzdem einsammelt.
- Ihn nicht stillschweigend mit `@Disabled` zu entschärfen, weil das die Abweichung verdeckt.
- Am Code selbst nichts zu ändern, das ist außerhalb von `src/test/java` ohnehin verboten.

**Entscheidung bei dir.** Ich sehe drei Wege:
1. **Abweichung im Code beheben** (`length < 11` → `length < 12`). Dann ist alles grün, und PIT misst. Das musst du außerhalb von `src/test` machen.
2. **Beschreibung korrigieren**, falls elf Zeichen gewollt sind. Dann passe ich den Test an die neue Beschreibung an, und ich lasse die Erwartung dann nicht mehr rot.
3. **Nur für die Messung** `@Disabled("Abweichung Beschreibung/Code, siehe Kommentar")` auf den einen Test setzen. Das ist eine Entscheidung, die du treffen musst, weil es die Pipeline-Regel umgeht.

Meine Empfehlung ist Weg 1 oder 2, denn nur so wird die Abweichung tatsächlich gelöst. Bei Weg 3 würde ich die Messung ohne Angabe der Abweichung nicht als vollständig werten.

Auch nach der Bereinigung erwarte ich einen überlebenden Mutanten: `length <= 11` in Zeile 10. Er lässt sich nur mit einem Test töten, der elf Zeichen akzeptiert, und das widerspräche der Beschreibung. Ich habe diesen Mutanten nicht aus dem PIT-Bericht gesehen, sondern aus dem Code abgeleitet.

Sag mir, welchen Weg du willst. Danach passe ich die Tests entsprechend an.
