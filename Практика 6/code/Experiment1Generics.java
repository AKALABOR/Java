import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Experiment1Generics {

    public static <T> T getFirstOrNull(List<T> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    // Початковий варіант (не приймає List<Integer>):
    // public static double sumNumbers(List<Number> numbers) { ... }

    // Виправлений варіант із верхньою межею wildcard:
    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0.0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void run() {
        System.out.println("=== Дослід 1: Generics, Object та Wildcards ===");

        GenericBox<BankTransaction> box = new GenericBox<>();
        BankTransaction tx = new BankTransaction("TX-001", 2450.50, LocalDate.of(2026, 11, 10));
        box.put(tx);
        BankTransaction retrieved = box.get();
        System.out.println("З GenericBox отримано: " + retrieved);

        // Помилка компіляції:
        // box.put("TX-002");

        List<BankTransaction> txList = Arrays.asList(
                tx,
                new BankTransaction("TX-002", 890.00, LocalDate.of(2026, 11, 11))
        );
        List<String> tags = Arrays.asList("UAH", "USD", "EUR");
        System.out.println("Перший елемент списку транзакцій: " + getFirstOrNull(txList));
        System.out.println("Перший елемент списку рядків: " + getFirstOrNull(tags));

        ObjectBox objBox = new ObjectBox();
        objBox.put("TX-002");
        try {
            BankTransaction wrong = (BankTransaction) objBox.get();
            System.out.println(wrong);
        } catch (ClassCastException e) {
            System.out.println("Спіймано виняток під час виконання (ObjectBox):");
            e.printStackTrace(System.out);
        }

        List<Integer> intAmounts = Arrays.asList(100, 250, 400);
        List<Number> mixedAmounts = Arrays.asList(100, 250.75, 400L);
        System.out.println("Сума List<Integer>: " + sumNumbers(intAmounts));
        System.out.println("Сума List<Number>: " + sumNumbers(mixedAmounts));
        System.out.println();
    }
}
