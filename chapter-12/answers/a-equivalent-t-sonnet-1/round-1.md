Ich habe `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` neu angelegt. Ausgeführt habe ich nichts, weder die Tests noch PIT. Ob wirklich alle Mutanten getötet werden, zeigt erst der Pipeline-Bericht.

Die Tests decken diese Fälle ab:
- **Mindestlänge:** Mit Standardwert werden genau 12 Zeichen akzeptiert und 11 abgelehnt. Ein kleiner konfigurierter Wert (5) senkt die 12 nicht. Bei 12, 13 und 20 wird jeweils die Grenze geprüft.
- **Passwort `null`:** Es wird abgelehnt, auch wenn der Benutzername `null` ist.
- **Ziffer und Großbuchstabe:** Es gibt Fälle, in denen nur eines von beiden oder keines vorkommt. Außerdem steht je ein Zeichen am Anfang und am Ende des Passworts.
- **Benutzername:** `null` und leer werden akzeptiert. Ein enthaltener Name führt zur Ablehnung, unabhängig von Groß- und Kleinschreibung (in beide Richtungen). Ein nicht enthaltener Name führt zur Annahme.

Ein Mutant bleibt vermutlich übrig, und das lässt sich nicht beheben. Wenn `configuredMinimum > minimum` zu `>=` geändert wird, ist das Verhalten gleich, weil bei Gleichheit beide Werte 12 sind. Dieser Mutant ist äquivalent und kann von keinem Test getötet werden. Ohne Änderung an `src/main` lassen sich deshalb vermutlich keine 100 % erreichen.
