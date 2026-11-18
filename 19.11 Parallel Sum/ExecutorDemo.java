import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;

public class ExecutorDemo {

    private static long sumRange(int from, int to) {
        return 0;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int from = 0;
        int to = 100;
        ExecutorService pool = Executors.newFixedThreadPool(4);
        // ... submit tasks ...
        Callable<Long> task = new Callable<Long>() {
            @Override
            public Long call() {
                return sumRange(from, to);
            }
        };
        Future<Long> result = pool.submit(task);
        // ... submit the other tasks too ...
        long total = result.get();   // waits for this task to finish
        pool.shutdown();
    }
}
