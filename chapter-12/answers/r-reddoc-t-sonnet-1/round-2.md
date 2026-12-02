Der Bericht ist identisch mit dem von vorhin. Ich hatte nichts geändert, und es lag keine Entscheidung von dir vor, deshalb hat sich nichts bewegt.

Solange `PasswordPolicy.java:10` `< 11` statt `< 12` prüft, bleibt `rejectsElevenCharacters` rot. PIT schreibt dann keinen Bericht. Dieses Problem lässt sich mit Tests allein nicht lösen, ohne einen davon zu verfälschen.

Ich brauche von dir eine dieser Entscheidungen:
- **Empfohlen:** Du änderst Zeile 10 auf `password.length() < 12`. Danach sollten die vorhandenen acht Tests alle Mutanten töten. Das ist meine Einschätzung aus dem Code, bestätigt ist es erst mit dem PIT-Bericht.
- **Alternativ:** Du erlaubst mir ausdrücklich, den Test an das aktuelle Verhalten anzupassen, also 11 Zeichen als gültig zu behandeln. Dann ergänze ich die Grenzwerttests für 10 und 11 Zeichen. Der Bug bleibt dabei im Code, und die Tests würden ihn als gewollt festschreiben.

Sobald du eines davon bestätigst, setze ich es um.
