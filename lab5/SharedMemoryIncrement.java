import java.util.concurrent.atomic.AtomicInteger;

public class SharedMemoryIncrement {
    public static void main(String[] args) {
        // Create an AtomicInteger object to hold the shared counter
        AtomicInteger counter = new AtomicInteger(0);

        // Number of threads to increment the counter simultaneously
        int numThreads = 5;
        Thread[] threads = new Thread[numThreads];

        // Create and start the threads
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new Thread(() -> {
                // Increment the counter 1000 times in each thread
                for (int j = 0; j < 1000; j++) {
                    counter.incrementAndGet();
                }
            });
            threads[i].start();
        }

        // Wait specifically for all created worker threads to finish
        try {
            for (Thread thread : threads) {
                thread.join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the final value of the counter
        System.out.println("Final Counter Value: " + counter.get());
    }
}