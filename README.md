# mutantenjagd

Beispielprojekt zum Buch "Mutation Testing in der Praxis".

## Voraussetzungen

- Java 21
- Maven 3.9

## Befehle

    mvn test
    mvn test-compile org.pitest:pitest-maven:mutationCoverage

Der HTML-Bericht liegt unter `target/pit-reports/index.html`.

## Stände und Tags

`main` trägt immer den neuesten Stand. Jeder Stand, auf den sich das Buch
bezieht, ist als Tag festgehalten:

| Tag                  | Stand                                                    |
|----------------------|----------------------------------------------------------|
| `kapitel-06-start`   | Ausgangszustand zu Kapitel 6: absichtlich schwache Tests |
| `kapitel-06-loesung` | Die Tests, wie Kapitel 6 sie repariert                   |

Mit `git checkout kapitel-06-start` wechselst du in den Ausgangszustand und
kannst die Aufgaben "Mutant des Kapitels" selbst lösen.

## Messwerte

Gemessen in GitHub Actions mit PIT 1.30.2, JUnit 6.1.3, Mockito 5.24.0,
Java 21.0.13 und Maven 3.9.15, ohne Angabe von `mutators`. Die
Zeilenabdeckung beträgt in beiden Ständen 22 von 22 Zeilen.

| Klasse             | Mutanten | Getötet am Start | Getötet in der Lösung |
|--------------------|----------|------------------|-----------------------|
| ShippingCalculator | 4        | 1                | 4                     |
| PriceCalculator    | 2        | 1                | 2                     |
| AgeCheck           | 3        | 2                | 3                     |
| OrderService       | 2        | 1                | 2                     |
| DiscountCalculator | 4        | 4                | 4                     |
| Summe              | 15       | 9                | 15                    |

- Start: Lauf 46259533926 auf Commit 56aa6d3
- Lösung: Lauf 46260979093 auf Commit d833bfb

## Messungen wiederholen

Der Workflow `Mutation testing` läuft bei jedem Pull Request und bei jedem
Push auf `main`. Er lässt sich auch von Hand starten, mit einem Wert für
`mutators` (etwa `STRONGER`). Der Bericht hängt als Artefakt `pit-report` am
Lauf, als HTML und als XML.
