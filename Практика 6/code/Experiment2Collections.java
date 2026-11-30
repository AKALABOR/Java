import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Experiment2Collections {
    private static final int INITIAL_SIZE = 100_000;
    private static final int OPS_COUNT = 1_000;
    private static final int RUNS = 3;

    public static void run() {
        System.out.println("=== Дослід 2: Продуктивність колекцій та видалення під час обходу ===");

        LocalDate baseDate = LocalDate.of(2026, 1, 1);
        List<BankTransaction> seed = new ArrayList<>(INITIAL_SIZE);
        for (int i = 0; i < INITIAL_SIZE; i++) {
            seed.add(new BankTransaction(
                    String.format("TX-%06d", i),
                    (i % 1000) + 10.5,
                    baseDate.plusDays(i % 365)
            ));
        }

        List<BankTransaction> searchTargets = new ArrayList<>(OPS_COUNT);
        for (int i = 0; i < OPS_COUNT; i++) {
            int idx = i * (INITIAL_SIZE / OPS_COUNT) + 50;
            searchTargets.add(new BankTransaction(
                    String.format("TX-%06d", idx),
                    0.0,
                    baseDate
            ));
        }

        for (int run = 1; run <= RUNS; run++) {
            ArrayList<BankTransaction> arrayList = new ArrayList<>(seed);
            LinkedList<BankTransaction> linkedList = new LinkedList<>(seed);
            HashSet<BankTransaction> hashSet = new HashSet<>(seed);

            long t0 = System.nanoTime();
            for (int i = 0; i < OPS_COUNT; i++) {
                arrayList.add(arrayList.size() / 2, new BankTransaction("INS-A-" + i, 500.0, baseDate));
            }
            long arrayListInsertMs = (System.nanoTime() - t0) / 1_000_000;

            t0 = System.nanoTime();
            for (int i = 0; i < OPS_COUNT; i++) {
                linkedList.add(linkedList.size() / 2, new BankTransaction("INS-L-" + i, 500.0, baseDate));
            }
            long linkedListInsertMs = (System.nanoTime() - t0) / 1_000_000;

            int foundA = 0;
            t0 = System.nanoTime();
            for (BankTransaction target : searchTargets) {
                if (arrayList.contains(target)) {
                    foundA++;
                }
            }
            long arrayListContainsMs = (System.nanoTime() - t0) / 1_000_000;

            int foundL = 0;
            t0 = System.nanoTime();
            for (BankTransaction target : searchTargets) {
                if (linkedList.contains(target)) {
                    foundL++;
                }
            }
            long linkedListContainsMs = (System.nanoTime() - t0) / 1_000_000;

            int foundH = 0;
            t0 = System.nanoTime();
            for (BankTransaction target : searchTargets) {
                if (hashSet.contains(target)) {
                    foundH++;
                }
            }
            long hashSetContainsNs = System.nanoTime() - t0;
            double hashSetContainsMs = hashSetContainsNs / 1_000_000.0;

            System.out.printf(
                    "Замір %d | ArrayList insert: %d мс, contains: %d мс (found=%d) | LinkedList insert: %d мс, contains: %d мс (found=%d) | HashSet contains: %.3f мс (found=%d)%n",
                    run, arrayListInsertMs, arrayListContainsMs, foundA,
                    linkedListInsertMs, linkedListContainsMs, foundL,
                    hashSetContainsMs, foundH
            );
        }

        System.out.println("\n--- Видалення з ArrayList під час обходу ---");
        List<BankTransaction> demoList = new ArrayList<>();
        demoList.add(new BankTransaction("TX-1", 150.0, baseDate));
        demoList.add(new BankTransaction("TX-2", 1200.0, baseDate));
        demoList.add(new BankTransaction("TX-3", 320.0, baseDate));
        demoList.add(new BankTransaction("TX-4", 890.0, baseDate));
        demoList.add(new BankTransaction("TX-5", 45.0, baseDate));

        List<BankTransaction> forEachCopy = new ArrayList<>(demoList);
        try {
            for (BankTransaction tx : forEachCopy) {
                if (tx.getAmount() < 500.0) {
                    forEachCopy.remove(tx);
                }
            }
        } catch (Exception e) {
            System.out.println("Помилка при видаленні в for-each:");
            e.printStackTrace(System.out);
        }

        List<BankTransaction> iteratorCopy = new ArrayList<>(demoList);
        System.out.println("Розмір до видалення через Iterator: " + iteratorCopy.size());
        Iterator<BankTransaction> it = iteratorCopy.iterator();
        while (it.hasNext()) {
            BankTransaction tx = it.next();
            if (tx.getAmount() < 500.0) {
                it.remove();
            }
        }
        System.out.println("Розмір після видалення через Iterator: " + iteratorCopy.size());
        System.out.println("Залишились елементи: " + iteratorCopy);
        System.out.println();
    }
}
