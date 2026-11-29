# mutantenjagd (Stand Kapitel 6)

Beispielprojekt zum Buch ueber Mutation Testing.

## Voraussetzungen

- Java 21
- Maven 3.9

## Befehle

    mvn test
    mvn test-compile org.pitest:pitest-maven:mutationCoverage

Der HTML-Bericht liegt unter `target/pit-reports/index.html`.

## Stand des Codes

- `DiscountCalculator` ist korrigiert (`>= 0`) und hat den parametrisierten Test.
- Alle anderen Tests sind absichtlich schwach. Sie gehoeren zu den
  Aufgaben "Mutant des Kapitels".

## Messplan

Ein Lauf ohne Angabe von `mutators`. Erwartet wird, dass diese Mutanten
ueberleben. Jede Zeile ist eine Hypothese, kein Messwert.

| Klasse             | Erwarteter Ueberlebender                    | Kapitel |
|--------------------|---------------------------------------------|---------|
| ShippingCalculator | Math: `cost + 3` wird `cost - 3`            | 2       |
| AgeCheck           | Conditionals Boundary: `>=` wird `>`        | 3       |
| OrderService       | Void Method Calls: `auditLog.record` fehlt  | 6       |
| PriceCalculator    | Math: `*` wird `/`                          | 6       |
| DiscountCalculator | keiner                                      | 5       |

Weitere Ueberlebende sind moeglich, vor allem in `ShippingCalculator`.
Genau diese Abweichungen sind interessant.

## Offene Risiken

- Mockito 5.24.0 mit JUnit 6.1.3 und PIT 1.30.2 ist ungetestet.
- Dieses Projekt wurde beim Schreiben nicht gebaut, weil Maven Central
  in der Schreibumgebung nicht erreichbar war. Nur die Klassen unter
  `src/main` wurden mit `javac` uebersetzt.
