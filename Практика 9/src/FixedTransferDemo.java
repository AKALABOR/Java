public class FixedTransferDemo {
    public static void transfer(Account from, Account to, int amount) {
        Account first = from.getId() < to.getId() ? from : to;
        Account second = from.getId() < to.getId() ? to : from;

        synchronized (first) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            synchronized (second) {
                from.withdraw(amount);
                to.deposit(amount);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account a1 = new Account(1, 1000);
        Account a2 = new Account(2, 1000);

        Thread t1 = new Thread(() -> transfer(a1, a2, 100));
        Thread t2 = new Thread(() -> transfer(a2, a1, 100));

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Завершено: a1=" + a1.getBalance() + ", a2=" + a2.getBalance());
    }
}
