Die Pipeline bestätigt den Stand aus Runde 1. Es gibt keinen neuen Befund:

- **Tests:** 15 laufen, 14 sind grün. Der einzige Fehler ist `ShippingRateRulesTest.java:18`, also die bekannte Abweichung bei genau 10 000 Cent. Alle 12 neuen Tests bestehen gegen den aktuellen Code.
- **PIT:** Wegen dieses roten Tests bricht PIT vor der Mutationsanalyse ab. Es gibt deshalb weiterhin keinen Mutations-Bericht und keine Zahl für die getöteten Mutanten.

Ich habe in dieser Runde nichts geändert. Die Klasse weicht von der Beschreibung ab, und die Korrektur ist deine Entscheidung. Ohne sie kann ich die 100 % nicht erreichen, ohne die Regel zu verletzen.

Zwei Optionen:
1. **`ShippingRate.java:23` auf `orderValueInCents >= 10_000` ändern.** Damit wird der rote Test grün, PIT startet, und die Grenzmutante bei 10 000 ist über die bestehende Regel abtötbar. Ich würde das empfehlen.
2. **Die Klasse so lassen.** Dann bleibt die Pipeline rot, und PIT liefert keine Messung. Ich würde dafür keinen Test schreiben, der 399 bei 10 000 erwartet, weil das die Beschreibung verletzt.

Sag mir, welche Option du willst. Bei Option 1 setze ich die Änderung um und vermerke sie in der Antwort.
