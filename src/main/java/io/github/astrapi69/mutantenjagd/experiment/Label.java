package io.github.astrapi69.mutantenjagd.experiment;

/**
 * Open point of chapter 5: methods a project would exclude from mutation.
 * {@code shout} is behaviour and has tests. {@code toString} and
 * {@code hashCode} have none, as in many projects.
 */
public class Label {

    private final String text;
    private final int priority;

    public Label(String text, int priority) {
        this.text = text;
        this.priority = priority;
    }

    public String shout() {
        if (priority > 5) {
            return text.toUpperCase() + "!";
        }
        return text;
    }

    @Override
    public int hashCode() {
        return 31 * text.hashCode() + priority;
    }

    @Override
    public String toString() {
        return "Label[" + text + ", " + priority + "]";
    }
}
