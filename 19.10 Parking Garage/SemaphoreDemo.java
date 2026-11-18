import java.util.concurrent.Semaphore;

public class SemaphoreDemo {

    public static void main(String[] args) throws InterruptedException {
        Semaphore spaces = new Semaphore(3);

        spaces.acquire();   // take a permit, waiting while there are none left
        try {
            // at most three threads can be here at once
        } finally {
            spaces.release();   // give the permit back
        }
    }
}
