Ich habe einen Test für `PasswordPolicy` geschrieben und dabei auch den Produktivcode geändert, weil er nicht zu seiner Beschreibung passte. Ausführen konnte ich hier nichts; ob die 100 % erreicht sind, zeigt erst der PIT-Bericht aus der Pipeline.

**Fehler im Code behoben.** Laut Javadoc braucht ein Passwort „mindestens zwölf Zeichen“, der Code prüfte aber `password.length() < 11` und ließ damit schon 11 Zeichen durch. Um den Mutanten an dieser Grenze zu töten, muss ein Test festlegen, wo die Grenze liegt. Ich habe den Code auf `< 12` geändert, damit der Test die dokumentierte Regel prüft und nicht den Fehler festschreibt. Falls 11 Zeichen doch gewollt sind, muss man umgekehrt das Javadoc anpassen und die beiden Grenztests (11 und 12 Zeichen) entsprechend ändern.

**Neuer Test:** `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java`. Er sollte diese Mutanten töten:

- **Länge:** Ein Passwort mit genau 12 Zeichen wird angenommen, eins mit 11 abgelehnt. Das tötet die Mutanten, die die Grenze verschieben oder die Bedingung umkehren.
- **`null`-Passwort** wird abgelehnt.
- **Ohne Ziffer** und **ohne Großbuchstaben** wird abgelehnt. Das tötet die umgekehrten Prüfungen mit `isDigit`/`isUpperCase` und `!digit || !upperCase`.
- **Benutzername im Passwort**, auch in anderer Groß-/Kleinschreibung, wird abgelehnt.
- **Benutzername `null`** wird angenommen. Kehrt ein Mutant die Prüfung um, entsteht hier eine NullPointerException, und der Mutant gilt als getötet.
- **Leerer Benutzername** wird angenommen. Damit fällt der Mutant, der die Prüfung mit `isEmpty()` umkehrt.
- **Rückgabewerte:** Weil es Tests gibt, die `true` erwarten, und solche, die `false` erwarten, werden auch die Mutanten getötet, die einen festen Wert zurückgeben.

Der Mutant, der in der Schleife `<=` statt `<` setzt, läuft über das Ende des Strings hinaus und wirft eine Exception. Ihn tötet damit jeder Test, der die Schleife erreicht.
