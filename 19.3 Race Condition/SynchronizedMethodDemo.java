public class SynchronizedMethodDemo {

    private int safeCount = 0;

    public synchronized void safeIncrement() {
        safeCount++;
    }

    public static void main(String[] args) {
        new SynchronizedMethodDemo().safeIncrement();
    }
}
