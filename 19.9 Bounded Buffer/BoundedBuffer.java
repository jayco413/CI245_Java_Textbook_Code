public class BoundedBuffer {

    private final int[] slots;
    private int count = 0;
    private int putIndex = 0;
    private int takeIndex = 0;

    public BoundedBuffer(int capacity) {
        slots = new int[capacity];
    }

    public synchronized void put(int value) throws InterruptedException {
        // ADD YOUR CODE HERE -- wait while the buffer is full
        slots[putIndex] = value;
        putIndex = (putIndex + 1) % slots.length;
        count++;
        // ADD YOUR CODE HERE, ONE LINE OF CODE
    }

    public synchronized int take() throws InterruptedException {
        // ADD YOUR CODE HERE -- wait while the buffer is empty
        int value = slots[takeIndex];
        takeIndex = (takeIndex + 1) % slots.length;
        count--;
        // ADD YOUR CODE HERE, ONE LINE OF CODE
        return value;
    }
}
