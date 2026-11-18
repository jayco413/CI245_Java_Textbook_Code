public class ProducerConsumer {

    private static final int CAPACITY = 5;
    private static final int VALUES = 20;

    public static void main(String[] args) throws InterruptedException {
        final BoundedBuffer buffer = new BoundedBuffer(CAPACITY);
        final int[] total = new int[1];

        Thread producer = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 1; i <= VALUES; i++) {
                        buffer.put(i);
                        System.out.println("Produced " + i);
                        Thread.sleep(50);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread consumer = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 1; i <= VALUES; i++) {
                        int value = buffer.take();
                        System.out.println("    Consumed " + value);
                        total[0] += value;
                        Thread.sleep(150);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("Consumer total: " + total[0]);
    }
}
