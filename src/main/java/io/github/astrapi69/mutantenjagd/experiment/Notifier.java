package io.github.astrapi69.mutantenjagd.experiment;

/**
 * Open point of chapter 3: the class whose mutants the dependent test is
 * asked about. Neither test class checks what {@code message} returns.
 */
public class Notifier {

    public String message(int count) {
        if (count > 1) {
            return count + " Nachrichten";
        }
        return "1 Nachricht";
    }
}
