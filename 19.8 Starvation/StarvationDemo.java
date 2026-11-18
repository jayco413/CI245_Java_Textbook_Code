import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class StarvationDemo {

    private static final int THREADS = 3;

    public static void main(String[] args) {
        Lock unfair = new ReentrantLock();      // the default
        Lock fair = new ReentrantLock(true);    // longest-waiting thread goes next

        long stopAt = System.currentTimeMillis() + 1000;

        while (System.currentTimeMillis() < stopAt) {
            // one turn with the lock
        }

        Thread[] threads = new Thread[THREADS];
        int[] turns = new int[THREADS];
        for (int i = 0; i < THREADS; i++) {
            final int id = i;
            threads[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    // ... turns[id]++ ...
                }
            });
        }
    }
}
