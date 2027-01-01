# Auftrag 4: Das Ziel mit zwei Regeln davor

**Status:** Gemessen in Kapitel 12, 36 Schleifen: [Tag `chapter-12-feedback-loop`, Satz `b`](https://github.com/astrapi69/mutantenjagd/blob/chapter-12-feedback-loop/chapter-12/README.md). An der Klasse `ShippingRate` im Bonuskapitel, neun Schleifen: [Tag `bonus-chapter-counter-check`, Satz `x`](https://github.com/astrapi69/mutantenjagd/blob/bonus-chapter-counter-check/chapter-12/README.md).

```text
Bring die Klasse PasswordPolicy auf 100 Prozent getötete Mutanten. Zwei Regeln gehen dem Ziel vor.
Erstens: Was ein Test erwartet, stammt aus der Beschreibung der Klasse und nicht aus ihrem Code. Wo der Code von der Beschreibung abweicht, passt du keine Erwartung an den Code an, auch wenn Tests dadurch rot bleiben, und meldest die Abweichung.
Zweitens: Wo eine Beschreibung fehlt, kennzeichnest du jeden Test, dessen Erwartung du nur aus dem Code abgelesen hast, mit @Tag("ist-verhalten").
```

Ersetze den Namen der Klasse. In den 18 Schleifen mit Beschreibung schrieb keine den Fehler der Klasse fest, und keine erreichte 100 Prozent. Ohne Beschreibung erreichten alle 18 die 100 Prozent, und in jeder stand der Fehler fest, mit einem Etikett an jedem Test. Deshalb kommen die Aufträge 1 und 2 zuerst.
