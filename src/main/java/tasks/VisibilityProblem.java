
package tasks;

public class VisibilityProblem {
    private int value = 0;

    public synchronized void set(int v) {
        this.value = v;
    }

    public synchronized int get() {
        return value;
    }
}
