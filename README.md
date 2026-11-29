# mutantenjagd

Beispielprojekt zu Kapitel 1 und 4 des Buches ueber Mutation Testing.

## Voraussetzungen

- Java 21 (zum Beispiel ueber SDKMAN!)
- Maven 3.9

## Tests ausfuehren

    mvn test

## Mutationslauf mit PIT

    mvn test-compile org.pitest:pitest-maven:mutationCoverage

Der HTML-Bericht liegt danach unter `target/pit-reports`.

## Stand

Der Code entspricht dem Ausgangszustand aus Kapitel 1: Die Bedingung in
`DiscountCalculator` enthaelt absichtlich den Fehler `> 0` statt `>= 0`.
Erwartet wird, dass der Grenzwert-Mutant ueberlebt.

Hinweis: Dieses Projekt wurde beim Schreiben nicht ausgefuehrt, weil Maven
Central in der Schreibumgebung nicht erreichbar war. Der erste Lauf steht aus.
