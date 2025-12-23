
package tasks;

public class CounterWithoutRace {
    private int value = 0;

    public synchronized void setValue(int value) {
        this.value = value;
    }

    synchronized void increment() {
       value++;
    }

    public synchronized  int get() {
        return value;
    }
}
