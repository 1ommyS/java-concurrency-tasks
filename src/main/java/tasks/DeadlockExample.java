
package tasks;

public class DeadlockExample {
    private final Object lockA = new Object();
    private final Object lockB = new Object();

    public void methodA() {
        synchronized (lockB){

        }
    }

    public void methodB() {
        synchronized (lockA){
            methodA();
        }
    }
}
