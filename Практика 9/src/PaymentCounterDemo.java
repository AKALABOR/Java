public class PaymentCounterDemo {
    static class PaymentCounter {
        private int count = 0;

        public void add() {
            count++;
        }

        public synchronized void addSync() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int threadsCount = 12;
        int increments = 40_000;
        int expected = threadsCount * increments;

        for (int run = 1; run <= 3; run++) {
            PaymentCounter counter = new PaymentCounter();
            Thread[] threads = new Thread[threadsCount];
            for (int i = 0; i < threadsCount; i++) {
                threads[i] = new Thread(() -> {
                    for (int j = 0; j < increments; j++) {
                        counter.add();
                    }
                });
                threads[i].start();
            }
            for (Thread t : threads) {
                t.join();
            }
            System.out.println("Без синхронізації #" + run + ": " + counter.getCount() + " / " + expected);
        }

        for (int run = 1; run <= 3; run++) {
            PaymentCounter counter = new PaymentCounter();
            Thread[] threads = new Thread[threadsCount];
            for (int i = 0; i < threadsCount; i++) {
                threads[i] = new Thread(() -> {
                    for (int j = 0; j < increments; j++) {
                        counter.addSync();
                    }
                });
                threads[i].start();
            }
            for (Thread t : threads) {
                t.join();
            }
            System.out.println("synchronized #" + run + ": " + counter.getCount() + " / " + expected);
        }
    }
}
