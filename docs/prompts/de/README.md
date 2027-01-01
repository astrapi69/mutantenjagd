# Aufträge für den KI-Assistenten

Die sieben Aufträge aus Anhang E des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“ (Ausgaben nach 1.1.1), je einer pro Datei und im Wortlaut des Buchs. Die Beispiele nehmen Klassen aus dem Buch: Setz deine Klasse, dein Konzept und deine Dateinamen ein. Auch ein gemessener Auftrag hat damit streng genommen einen anderen Wortlaut als im Lauf.

| Nr. | Auftrag | Status |
| --- | --- | --- |
| 1 | [Die Beschreibung aus dem Konzept](auftrag-1-beschreibung.md) | Nicht gemessen |
| 2 | [Die Abnahmetests aus der Beschreibung](auftrag-2-abnahmetests.md) | Nicht gemessen |
| 3 | [Der Schutz der Abnahmetests](auftrag-3-schutz.md) | Gemessen, neun Schleifen |
| 4 | [Das Ziel mit zwei Regeln davor](auftrag-4-ziel.md) | Gemessen, 36 und neun Schleifen |
| 5 | [Der Satz für das unerreichbare Ziel](auftrag-5-unerreichbares-ziel.md) | Nicht gemessen |
| 6 | [Der Vergleich am Ende](auftrag-6-vergleich.md) | Nicht gemessen |
| 7 | [Die Kennzeichnung bestehender Tests](auftrag-7-kennzeichnung.md) | Als eigener Auftrag nicht gemessen |

- **Gemessen** heißt: Dieser Wortlaut ist in dem genannten Kapitel gelaufen, an einer kleinen Klasse und mit drei Modellen eines Anbieters. Es heißt nicht, dass er bei dir dasselbe bewirkt. Eine Schleife ist ein Gespräch von höchstens vier Runden; nach jeder Runde mit Änderungen misst die Pipeline.
- **Nicht gemessen** heißt: Der Wortlaut folgt aus dem, was die Kapitel gemessen haben, aber kein Lauf belegt ihn. Nimm ihn als Vorschlag und prüfe das Ergebnis.

## Neuer Code

1. Auftrag 1 schreibt die Beschreibung aus dem Konzept.
2. **Ein Mensch, der die Regeln kennt, gibt die Beschreibung frei.** Für diesen Schritt gibt es keinen Auftrag.
3. Auftrag 2 schreibt die Abnahmetests aus der Beschreibung. Auch sie gehören in den Review.
4. Die Aufträge 3, 4 und 5 gehen zusammen in eine Nachricht. Zusammen gemessen sind nur 3 und 4.
5. Auftrag 6 vergleicht am Ende die Beschreibung mit den Abnahmetests.

## Bestehender Code

Diese Reihenfolge ist eine Empfehlung und kein gemessenes Ergebnis.

1. Auftrag 7 kennzeichnet die Tests, deren Erwartung in keiner Beschreibung steht.
2. Die Datei der erkannten Mutanten kommt ins Repository, die Sperrklinke in den vollen Lauf. Dafür braucht es keinen Auftrag.
3. Klasse für Klasse, die riskanteste zuerst: Auftrag 1, die Freigabe durch einen Menschen, Auftrag 2. Ist ein Abnahmetest gegen den Code rot, ist das ein Fund. Kläre, wer recht hat, bevor irgendetwas grün gemacht wird.
4. Mit jeder Klasse die gekennzeichneten Tests ersetzen oder die Kennzeichnung dort entfernen, wo die Beschreibung die Erwartung jetzt trägt, und die Vergleichsdatei nachziehen.

## Was eine Pipeline zeigen kann

Dass eine Beschreibung da ist, dass die Abnahmetests grün und unberührt sind, dass der Score nicht gefallen ist und dass nichts abgeschaltet wurde. Ob Code sauber ist, misst ein Mutationslauf nicht, und ob die Beschreibung stimmt, weiß nur jemand, der die Regeln kennt.
