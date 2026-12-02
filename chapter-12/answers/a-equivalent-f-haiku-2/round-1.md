Ich habe die Tests und die Änderung an `PasswordPolicy` geschrieben, aber nichts ausgeführt. Ob 100 % erreicht sind, zeigt erst der PIT-Lauf der Pipeline.

**Änderungen**

1. **`src/main/java/.../password/PasswordPolicy.java`**: Die `if`-Verzweigung für die Mindestlänge ist durch `Math.max(DEFAULT_MINIMUM_LENGTH, configuredMinimum)` ersetzt. Das Verhalten bleibt gleich. Der Grund: Die Mutante `configuredMinimum > minimum` → `>=` ist äquivalent, weil bei `configuredMinimum == 12` beide Varianten 12 liefern. Kein Test kann eine äquivalente Mutante töten. Ohne diese Umstellung käme die Klasse also nicht auf 100 %. Falls du die ursprüngliche `if`-Form behalten willst, bleibt genau diese eine Mutante offen.

2. **`src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`** (neu, 29 Tests). Sie decken ab:
   - **Länge:** 12 Zeichen akzeptiert, 11 abgelehnt, leer und `null` abgelehnt. Die Grenzwerte treffen die `<`/`<=`-Mutante und die Negation der Längenbedingung.
   - **Konfigurierte Mindestlänge:** Werte unter 12 (5, 10, -3) ändern nichts. 16 wird exakt durchgesetzt (16 akzeptiert, 15 abgelehnt). Das trifft die Negation und die Konstante 12 im Max.
   - **Ziffer und Großbuchstabe:** einzeln fehlend, beide fehlend, an Anfang oder Ende. Das trifft die Negationen, die Schleifenmutanten (`i++`→`i--`, `<`→`<=`) und die Rückgabewerte `true`/`false`.
   - **Benutzername:** `null`, leer, nicht enthalten, enthalten (auch ohne Beachtung der Groß-/Kleinschreibung). Das trifft `==` null, `isEmpty()`, `contains`, `toLowerCase()`, und die Rückgabewerte auf Zeile 38.

**Nicht geprüft:** Kompilierung, Testlauf und PIT. Ich habe die Zeichenanzahl der Testpasswörter von Hand nachgezählt. Falls PIT trotzdem Überlebende meldet, schicke mir den Bericht, dann passe ich die Tests an.
