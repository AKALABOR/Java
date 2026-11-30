import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        experiment1();
        System.out.println();
        experiment2();
        System.out.println();
        experiment3();
    }

    public static <E> void printListSize(List<E> list) {
        System.out.println("Розмір списку: " + list.size());
    }

    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0.0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    private static void experiment1() {
        System.out.println("=== Дослід 1: Узагальнення ===");
        Box<Transaction> box = new Box<>();
        box.put(new Transaction("TX-1", 250.0, LocalDate.of(2026, 11, 1)));
        System.out.println("Box<Transaction>: " + box.get().getId());

        ObjectBox objBox = new ObjectBox();
        objBox.put("abc");
        try {
            Transaction t = (Transaction) objBox.get();
            System.out.println(t.getId());
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }

        List<Integer> ints = Arrays.asList(10, 20, 30);
        List<Double> doubles = Arrays.asList(1.5, 2.5);
        printListSize(ints);
        System.out.println("sum(ints) = " + sumNumbers(ints));
        System.out.println("sum(doubles) = " + sumNumbers(doubles));
    }

    private static void experiment2() {
        System.out.println("=== Дослід 2: Колекції (100 000 елементів) ===");
        int count = 100_000;
        LocalDate baseDate = LocalDate.of(2026, 11, 1);

        for (int run = 1; run <= 3; run++) {
            List<Transaction> arrayList = new ArrayList<>(count);
            List<Transaction> linkedList = new LinkedList<>();
            Set<Transaction> hashSet = new HashSet<>(count * 2);

            for (int i = 0; i < count; i++) {
                Transaction tx = new Transaction("TX-" + i, i * 1.5, baseDate);
                arrayList.add(tx);
                linkedList.add(tx);
                hashSet.add(tx);
            }

            long t0 = System.nanoTime();
            for (int i = 0; i < 1000; i++) {
                arrayList.add(arrayList.size() / 2, new Transaction("INS-" + i, 10.0, baseDate));
            }
            long arrInsertMs = (System.nanoTime() - t0) / 1_000_000;

            t0 = System.nanoTime();
            for (int i = 0; i < 1000; i++) {
                linkedList.add(linkedList.size() / 2, new Transaction("INS-" + i, 10.0, baseDate));
            }
            long lnkInsertMs = (System.nanoTime() - t0) / 1_000_000;

            Transaction target = new Transaction("TX-99999", 0, baseDate);

            t0 = System.nanoTime();
            for (int i = 0; i < 1000; i++) {
                arrayList.contains(target);
            }
            long arrContainsMs = (System.nanoTime() - t0) / 1_000_000;

            t0 = System.nanoTime();
            for (int i = 0; i < 1000; i++) {
                linkedList.contains(target);
            }
            long lnkContainsMs = (System.nanoTime() - t0) / 1_000_000;

            t0 = System.nanoTime();
            for (int i = 0; i < 1000; i++) {
                hashSet.contains(target);
            }
            long setContainsMs = (System.nanoTime() - t0) / 1_000_000;

            System.out.printf(
                    "Замір %d | ArrayList ins=%d мс, contains=%d мс | LinkedList ins=%d мс, contains=%d мс | HashSet contains=%d мс%n",
                    run, arrInsertMs, arrContainsMs, lnkInsertMs, lnkContainsMs, setContainsMs);
        }

        List<Transaction> list = new ArrayList<>();
        list.add(new Transaction("TX-1", 100.0, baseDate));
        list.add(new Transaction("TX-2", 500.0, baseDate));
        list.add(new Transaction("TX-3", 50.0, baseDate));

        try {
            for (Transaction t : list) {
                if (t.getAmount() < 200.0) {
                    list.remove(t);
                }
            }
        } catch (Exception e) {
            System.out.println("for-each remove: " + e.getClass().getName());
        }

        Iterator<Transaction> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getAmount() < 200.0) {
                it.remove();
            }
        }
        System.out.println("Після Iterator.remove() залишилось: " + list.size());
    }

    private static void experiment3() {
        System.out.println("=== Дослід 3: equals, hashCode та HashSet ===");
        LocalDate d = LocalDate.of(2026, 11, 1);

        Set<TransactionNoEquals> set1 = new HashSet<>();
        set1.add(new TransactionNoEquals("TX-10", 100.0, d));
        set1.add(new TransactionNoEquals("TX-10", 200.0, d));
        boolean c1 = set1.contains(new TransactionNoEquals("TX-10", 300.0, d));
        System.out.println("Без equals/hashCode: size=" + set1.size() + ", contains=" + c1);

        Set<TransactionEqualsOnly> set2 = new HashSet<>();
        set2.add(new TransactionEqualsOnly("TX-10", 100.0, d));
        set2.add(new TransactionEqualsOnly("TX-10", 200.0, d));
        boolean c2 = set2.contains(new TransactionEqualsOnly("TX-10", 300.0, d));
        System.out.println("Лише equals: size=" + set2.size() + ", contains=" + c2);

        Set<Transaction> set3 = new HashSet<>();
        Transaction tx1 = new Transaction("TX-10", 100.0, d);
        set3.add(tx1);
        set3.add(new Transaction("TX-10", 200.0, d));
        boolean c3 = set3.contains(new Transaction("TX-10", 300.0, d));
        System.out.println("equals + hashCode: size=" + set3.size() + ", contains=" + c3);

        tx1.setId("TX-99");
        System.out.println("Після зміни id на TX-99: contains(TX-99)="
                + set3.contains(new Transaction("TX-99", 100.0, d)));
        System.out.println("Після зміни id на TX-99: contains(TX-10)="
                + set3.contains(new Transaction("TX-10", 100.0, d)));
    }
}
