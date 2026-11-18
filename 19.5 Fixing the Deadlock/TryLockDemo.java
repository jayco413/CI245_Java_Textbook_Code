import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TryLockDemo {

    public static void main(String[] args) throws InterruptedException {
        Lock lock2 = new ReentrantLock();
        if (lock2.tryLock(100, TimeUnit.MILLISECONDS)) {
            try {
                // holding lock2 as well
            } finally {
                lock2.unlock();
            }
        } else {
            // gave up after 100 milliseconds: let go of what you hold, wait, retry
        }
    }
}
