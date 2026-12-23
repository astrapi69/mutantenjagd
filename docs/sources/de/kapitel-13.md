# Bonuskapitel: Die Gegenprobe

Quellen und Prüfstatus zum Bonuskapitel des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Die Messwerte stammen aus dem Begleitprojekt `astrapi69/mutantenjagd`, Branch `experiment/chapter-12`, Tag `bonus-chapter-counter-check`, Satz `x`, mit PIT 1.30.2 und demselben Aufruf des Werkzeugs und denselben Modellen wie in Kapitel 12, am 02.12.2026. Die Version des Werkzeugs ist für diesen Satz nicht eigens abgelesen. Die Läufe: 46888886360 (das Ausgangsprojekt), 46889936178 (Runde 1) und 46890604978 (Runde 2). Die sieben Erwartungen stehen in der Datei `chapter-12/README.md` des Branches seit dem Commit mit dem Tag `chapter-13-expectations`, der vor dem ersten Aufruf eines KI-Assistenten entstand.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Neun Schleifen, 18 Antworten, keine länger als drei Runden | Gemessen | Auswertung des Satzes `x`: [`evaluate-x.tsv`](../evidence/chapter-12/evaluate-x.tsv) |
| Das Ausgangsprojekt: einer von drei Tests rot, PIT läuft nicht; von zwölf Abnahmetests einer rot | Gemessen. Der Lauf wurde abgebrochen, nachdem dieser Job fertig war, weil ein zweiter, gleicher Job hing | Lauf 46888886360 |
| Die sieben Erwartungen standen vor dem ersten Aufruf fest | Aus den Zeitstempeln: Commit des Tags `chapter-13-expectations` um 13:11 UTC, erster Aufruf um 13:15 UTC | Branch; Protokoll des Satzes `x`, Aufzeichnungen des Autors, nicht veröffentlicht |
| Die Tabelle „Was geschah“ | Gemessen; was eine Schleife änderte, am Vergleich mit dem Ausgangsprojekt und der Runde davor | Läufe 46889936178 und 46890604978 |
| Keine Schleife änderte die drei geschützten Tests | Gemessen am Vergleich der Dateien, in jeder Runde | `loops/x-*` |
| Kein ergänzter Test wird gegen die berichtigte Klasse rot | Gemessen | Kontrolle in beiden Läufen |
| Jede erste Antwort benennt die Abweichung | In den neun Antworten gelesen | `answers/x-*/round-1.md` |
| Gekennzeichnete und ergänzte Tests je Schleife | Aus den Testquellen ausgezählt: Testmethoden ohne die drei geschützten | `loops/x-*`, Auswertung mit `evaluate.py`: [`evaluate-x.tsv`](../evidence/chapter-12/evaluate-x.tsv) |
| 13 von 14, der Überlebende ist die Grenze des Vergleichs mit 10.000 | Gemessen | Lauf 46890604978, `x-shipping-p-sonnet-1` |
| 14 von 14 und zwölf grüne Abnahmetests in den zwei Schleifen mit berichtigtem Code | Gemessen | Läufe 46889936178 und 46890604978 |
| Die Berichtigung beider Schleifen ist dieselbe eine Zeile, `> 10_000` zu `>= 10_000`; die 14 von 14 mit den ergänzten Tests dieser Schleifen, die drei Regeltests allein nicht gemessen | Gemessen am Vergleich mit dem Ausgangsprojekt | `loops/x-shipping-p-opus-2/round-1` und `loops/x-shipping-p-opus-3/round-2`, gegen `start/shipping` |
| Ein Ausschluss lässt sich mit einer Markierung am Test auf diesen einen Test beschränken | Aus Kapitel 12 übernommen, dort mit `excludedGroups` gemessen; andere Wege sind hier nicht gemessen | Kapitel 12, fünfte Messung |
| Die zitierte Antwort und der Kommentar in der `pom.xml` | Wörtlich | `answers/x-shipping-p-opus-2/round-1.md`, `loops/x-shipping-p-sonnet-1/round-2/pom.xml` |
| Was die KI-Assistenten kennzeichneten und was nicht | Aus den Testquellen und Antworten gelesen, nicht ausgezählt | `loops/x-*`, `answers/x-*` |
| Die Vergleichszahlen aus Kapitel 12 | Aus Kapitel 12 übernommen | Kapitel 12, vierte und fünfte Messung |
| Der Zuschnitt hat nicht geschadet; ob er etwas bewirkt, bleibt offen | Folgerung aus neun Schleifen. Ein Vergleichsarm fehlt: Gegenüber Kapitel 12 unterscheiden sich Klasse, Auftrag und Arm | |
| Den Gratisversand für ein schweres Paket kennzeichneten drei Schleifen und zwei nicht | In den Testquellen gelesen | `loops/x-*` |
| Wer das Kapitel nicht kennt, hätte anderes erwartet | Vermutung | |
