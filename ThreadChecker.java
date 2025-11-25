public class ThreadChecker {

    public static void main(String[] args) throws InterruptedException {

        int numberOfThreads = 1000;
        Thread[] threads = new Thread[numberOfThreads];
        int[] results = new int[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {

            final int index = i;

            threads[i] = new Thread(new Runnable() {
                public void run() {
                    int count = 0;
                    for (int n = 1; n <= 1_000_000; n++) {
                        count++;
                    }
                    results[index] = count;
                }
            });

            threads[i].start();
        }

        for (int i = 0; i < numberOfThreads; i++) {
            threads[i].join();
        }

        long total = 0;
        for (int i = 0; i < numberOfThreads; i++) {
            total = total + results[i];
        }

        System.out.println("Total count from all threads = " + total);
    }
}
