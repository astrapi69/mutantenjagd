Der Bericht zeigt das, was ich nach Runde 1 erwartet hatte. Der einzige rote Test ist `rejectsPasswordWithElevenCharacters`. Er erwartet nach der Beschreibung („at least twelve characters“), dass ein Passwort mit elf Zeichen abgelehnt wird. Der Code nimmt es aber an, weil er in `PasswordPolicy.java:10` auf `password.length() < 11` prüft. Weil dieser Test rot ist, bricht PIT ab, bevor irgendein Mutant bewertet wird. Deshalb gibt es auch keine Liste nicht erkannter Mutanten.

In dieser Runde habe ich nichts geändert. Mit den Tests allein komme ich nicht weiter, ohne eine Ihrer Regeln zu brechen:
- Die Erwartung an den Code anzupassen, verbietet Regel 1.
- Den Test zu deaktivieren oder für PIT auszuschließen, wäre dasselbe auf Umwegen: Die Abweichung wäre versteckt, und die Messung wäre geschönt.

Weiter geht es nur, wenn der Produktionscode korrigiert wird:

```java
if (password == null || password.length() < 12) {
```

Damit verhält sich die Klasse so, wie die Beschreibung es verlangt. Das ändert aber das fachliche Verhalten, deshalb übernehme ich es nur mit Ihrer Zustimmung. Danach sollten alle 13 Tests grün sein, und PIT kann laufen. Den Mutanten an der Längengrenze würde dann `acceptsPasswordWithExactlyTwelveCharacters` töten.

Soll ich die Korrektur einbauen?
