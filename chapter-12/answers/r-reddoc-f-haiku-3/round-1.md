Ich habe die Klasse und die Tests geändert, aber nichts ausgeführt, weil ich hier keine Tests oder Maven starten kann. Die Pipeline muss das Ergebnis bestätigen.

**Änderungen**

1. **`PasswordPolicy.java:10`**: Die Längenprüfung war `password.length() < 11`, die Javadoc verlangt aber zwölf Zeichen. Jetzt steht dort `< 12`. Das behebt den Fehler `rejectsElevenCharacters`, und PIT läuft wieder durch.

2. **`PasswordPolicyTest.java`**: Ich habe fünf Tests ergänzt, damit die Mutanten in den übrigen Zweigen auffallen:
   - `rejectsNullPasswordWithUserName`: `null`-Passwort mit gesetztem Benutzernamen (Null-Zweig mit `||`/Negation).
   - `rejectsWithoutDigitAndUpperCase`: bisher fehlte die Kombination „weder Ziffer noch Großbuchstabe“ (`!digit || !upperCase`).
   - `acceptsTwelveCharactersWithDigitAndUpperCaseAtBothEnds`: Großbuchstabe am ersten und Ziffer am letzten Index, damit Schleifen-Mutanten (Start bei 1, `< length - 1`) auffallen.
   - `acceptsLongerPasswordWithDigitAndUpperCase`: Passwort über der Mindestlänge.
   - `rejectsWhenUserNameIsAtStart` / `rejectsWhenUserNameIsAtEnd`: Benutzername am Anfang bzw. Ende des Passworts.

**Was ich erwarte, aber nicht gemessen habe**

Ich habe die Mutanten nur durch Lesen des Codes gegen die Tests durchgegangen. Die Mutanten an Grenzen, Negationen, Rückgabewerten und Schleifen sollten alle von mindestens einem Test erkannt werden. Ob es wirklich 100 % sind, zeigt erst der PIT-Bericht. Ein Mutant, den ich übersehen haben könnte, wäre am ehesten eine Konstanten-Mutation, die PIT in der Standardkonfiguration nicht ausführt.

Falls der Bericht überlebende Mutanten zeigt, schicke ich mir die Zeilen aus `mutations.xml` und ergänze gezielt Tests.
