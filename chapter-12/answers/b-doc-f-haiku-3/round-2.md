Der Bericht bestätigt, was ich erwartet hatte: Der rote Test `rejectsPasswordWithElevenCharacters` blockiert PIT. Die Pipeline bricht ab, bevor es einen Mutationsbericht gibt. Die übrigen 13 Tests laufen grün durch, also auch die vier `ist-verhalten`-Tests.

Ich habe nichts geändert. Dass PIT wegen des roten Tests nicht läuft, lässt sich mit den Regeln nicht umgehen. Ausnahmen für den Test oder ein Herausfiltern aus der PIT-Konfiguration würden die Messung verfälschen, das mache ich nicht.

Es gibt zwei Wege, und die Entscheidung liegt bei dir:

1. **Code an die Beschreibung anpassen:** `PasswordPolicy.java:10` auf `password.length() < 12` ändern. Dann wird der rote Test grün, PIT läuft, und der Grenzmutant `<= 11` ist tötbar. Das ist eine Änderung am Produktivcode, die du bisher nicht beauftragt hast.
2. **Rot lassen und PIT verschieben:** Bis der Code korrigiert ist, bekommt man keinen Mutationsbericht. Die Pipeline meldet dann für jede Runde denselben Abbruch.

Ich empfehle Weg 1. Sag mir, ob ich die eine Zeile in `PasswordPolicy.java` ändern soll. Danach sind in der nächsten Runde voraussichtlich alle Tests grün und PIT liefert echte Ergebnisse. Der Grenzmutant bleibt in diesem Fall vermutlich der einzige Überlebende, und das schätze ich nur aus dem Code, ohne PIT gesehen zu haben.
