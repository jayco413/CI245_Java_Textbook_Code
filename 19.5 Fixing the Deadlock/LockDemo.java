import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockDemo {

    public static void main(String[] args) {
        Lock lock1 = new ReentrantLock();

        lock1.lock();
        try {
            // only one thread at a time can be here
        } finally {
            lock1.unlock();
        }
    }
}
