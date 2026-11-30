import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Experiment3HashSetEquality {

    public static void run() {
        System.out.println("=== Дослід 3: equals, hashCode та мутація ключа в HashSet ===");
        LocalDate d1 = LocalDate.of(2026, 11, 1);
        LocalDate d2 = LocalDate.of(2026, 11, 2);
        LocalDate d3 = LocalDate.of(2026, 11, 3);

        // 1. Без перевизначення equals і hashCode
        Set<TransactionNoEqualsNoHash> set1 = new HashSet<>();
        set1.add(new TransactionNoEqualsNoHash("TX-777", 500.0, d1));
        set1.add(new TransactionNoEqualsNoHash("TX-777", 750.0, d2));
        boolean contains1 = set1.contains(new TransactionNoEqualsNoHash("TX-777", 900.0, d3));
        System.out.println("1) Без equals і hashCode: size = " + set1.size() + ", contains = " + contains1);

        // 2. Перевизначено лише equals
        Set<TransactionEqualsOnly> set2 = new HashSet<>();
        set2.add(new TransactionEqualsOnly("TX-777", 500.0, d1));
        set2.add(new TransactionEqualsOnly("TX-777", 750.0, d2));
        boolean contains2 = set2.contains(new TransactionEqualsOnly("TX-777", 900.0, d3));
        System.out.println("2) Лише equals: size = " + set2.size() + ", contains = " + contains2);

        // 3. Перевизначено equals і hashCode
        Set<BankTransaction> set3 = new HashSet<>();
        BankTransaction t1 = new BankTransaction("TX-777", 500.0, d1);
        BankTransaction t2 = new BankTransaction("TX-777", 750.0, d2);
        set3.add(t1);
        set3.add(t2);
        boolean contains3 = set3.contains(new BankTransaction("TX-777", 900.0, d3));
        System.out.println("3) Обидва equals і hashCode: size = " + set3.size() + ", contains = " + contains3);

        // 4. Зміна ключа рівності (id) після додавання у HashSet
        System.out.println("Хеш t1 до зміни id: " + t1.hashCode());
        t1.setId("TX-999");
        System.out.println("Хеш t1 після зміни id на TX-999: " + t1.hashCode());
        System.out.println("4) Після зміни ключа:");
        System.out.println("   size = " + set3.size());
        System.out.println("   contains(t1) = " + set3.contains(t1));
        System.out.println("   contains(новий з id 'TX-777') = " + set3.contains(new BankTransaction("TX-777", 500.0, d1)));
        System.out.println("   contains(новий з id 'TX-999') = " + set3.contains(new BankTransaction("TX-999", 500.0, d1)));
        System.out.println("   Фактичний вміст множини: " + set3);
    }
}
