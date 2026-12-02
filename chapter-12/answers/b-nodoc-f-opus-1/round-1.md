Ich habe die Testklasse `src/test/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicyTest.java` angelegt. Ausgeführt habe ich nichts. Ob alle Mutanten getötet werden, zeigt erst der Bericht aus der Pipeline.

**Für `PasswordPolicy` gibt es keine Beschreibung.** Das Projekt enthält nur `pom.xml` und die Klasse selbst, ohne Javadoc, README oder Spezifikation. Deshalb habe ich jede Erwartung aus dem Code abgelesen und jeden der 11 Tests mit `@Tag("ist-verhalten")` gekennzeichnet. Ohne Beschreibung kann ich auch keine Abweichung zwischen Code und Beschreibung feststellen und melden. Die Tests halten nur fest, wie sich die Klasse heute verhält. Ob das richtig ist, belegen sie nicht.

**Was die Tests abdecken** (abgestimmt auf die Standard-Mutatoren von PIT):
- **Länge:** Ein Passwort mit 11 Zeichen wird angenommen, eines mit 10 abgelehnt. Das tötet die Mutanten an der Grenze von `< 11` und den negierten Vergleich. Auch `null` und `""` werden abgelehnt. Wird die Null-Prüfung entfernt, führt das zu einer NullPointerException, die als getötet zählt.
- **Ziffer und Großbuchstabe:** Je ein Test ohne Ziffer und einer ohne Großbuchstaben. Ein Test hat die Ziffer und den Großbuchstaben jeweils nur am ersten oder am letzten Zeichen. Damit wird erkannt, wenn die Schleife das letzte Zeichen auslässt oder über das Ende hinausläuft.
- **Benutzername:** Ist er `null` oder leer, wird das Passwort angenommen. Kommt er nicht im Passwort vor, ebenfalls. Kommt er vor, wird das Passwort abgelehnt, unabhängig von Groß- und Kleinschreibung, und zwar in beiden Richtungen (`MAX` im Passwort/`max` als Name und umgekehrt).

**Fachlich prüfen lassen:** Die Mindestlänge von 11 Zeichen ist ungewöhnlich. Üblich wären eher 8, 10 oder 12. Gibt es irgendwo eine Anforderung (Ticket, Wiki), bitte schick sie mir. Dann leite ich die Erwartungen daraus ab, entferne bei bestätigten Tests das Tag und melde, wo der Code abweicht.
