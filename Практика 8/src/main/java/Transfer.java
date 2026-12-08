public class Transfer {
    public static double fee(double amount) {
        if (amount < 10.0 || amount > 100_000.0) {
            throw new IllegalArgumentException("Сума поза межами 10..100000: " + amount);
        }
        return Math.max(5.0, amount * 0.005);
    }
}
