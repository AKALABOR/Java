import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("TX-101", 1200.0, LocalDate.of(2026, 11, 1)),
                new Transaction("TX-102", 7500.0, LocalDate.of(2026, 11, 2)),
                new Transaction("TX-103", 4800.0, LocalDate.of(2026, 11, 3)),
                new Transaction("TX-104", 12300.0, LocalDate.of(2026, 11, 4)),
                new Transaction("TX-105", 5000.0, LocalDate.of(2026, 11, 5)),
                new Transaction("TX-106", 9100.0, LocalDate.of(2026, 11, 6)),
                new Transaction("TX-107", 350.0, LocalDate.of(2026, 11, 7)),
                new Transaction("TX-108", 6400.0, LocalDate.of(2026, 11, 8))
        );

        experiment1(transactions);
        System.out.println();
        experiment2(transactions);
        System.out.println();
        experiment3(transactions);
    }

    private static void experiment1(List<Transaction> source) {
        System.out.println("=== Дослід 1: Сортування ===");

        List<Transaction> list1 = new ArrayList<>(source);
        list1.sort(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction a, Transaction b) {
                return Double.compare(a.getAmount(), b.getAmount());
            }
        });
        System.out.println("Анонімний клас: " + list1);

        List<Transaction> list2 = new ArrayList<>(source);
        list2.sort((a, b) -> Double.compare(a.getAmount(), b.getAmount()));
        System.out.println("Лямбда-вираз: " + list2);

        List<Transaction> list3 = new ArrayList<>(source);
        list3.sort(Comparator.comparingDouble(Transaction::getAmount));
        System.out.println("Comparator.comparingDouble: " + list3);
    }

    private static double sumOver5000Loop(List<Transaction> list) {
        double sum = 0.0;
        for (Transaction t : list) {
            if (t.getAmount() > 5000.0) {
                sum += t.getAmount();
            }
        }
        return sum;
    }

    private static void experiment2(List<Transaction> list) {
        System.out.println("=== Дослід 2: Stream API та лінивість ===");
        double loopSum = sumOver5000Loop(list);
        double streamSum = list.stream()
                .filter(t -> t.getAmount() > 5000.0)
                .mapToDouble(Transaction::getAmount)
                .sum();
        System.out.println("цикл: " + loopSum + " потік: " + streamSum);

        System.out.println("Без термінальної операції:");
        Stream<Transaction> lazyStream = list.stream()
                .filter(t -> t.getAmount() > 5000.0)
                .peek(t -> System.out.println("peek " + t.getId()));
        System.out.println("Потік створено, але не запущено: " + lazyStream.getClass().getSimpleName());

        System.out.println("З термінальною операцією:");
        double peekSum = list.stream()
                .filter(t -> t.getAmount() > 5000.0)
                .peek(t -> System.out.println("peek " + t.getId()))
                .mapToDouble(Transaction::getAmount)
                .sum();
        System.out.println("Підсумок: " + peekSum);
    }

    private static void experiment3(List<Transaction> list) {
        System.out.println("=== Дослід 3: Optional ===");
        Optional<Transaction> missing = list.stream()
                .filter(t -> t.getAmount() > 10_000_000.0)
                .findFirst();
        System.out.println(missing);

        try {
            missing.get();
        } catch (NoSuchElementException e) {
            System.out.println("Exception: " + e);
        }

        String missingId = missing
                .map(Transaction::getId)
                .orElse("не знайдено");
        String foundId = list.stream()
                .filter(t -> t.getAmount() > 5000.0)
                .findFirst()
                .map(Transaction::getId)
                .orElse("не знайдено");

        System.out.println("пошук без результату: " + missingId);
        System.out.println("пошук за умовою досліду 2: " + foundId);
    }
}
