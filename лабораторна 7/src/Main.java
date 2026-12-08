import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Використання: java Main <файл> <ключ>");
            return;
        }

        String filePath = args[0];
        String searchId = args[1];

        List<String> rawLines;
        try (Stream<String> lines = Files.lines(Paths.get(filePath), StandardCharsets.UTF_8)) {
            rawLines = lines
                    .skip(1)
                    .filter(l -> !l.trim().isEmpty())
                    .collect(Collectors.toList());
        }

        List<Transaction> uniqueTransactions = rawLines.stream()
                .map(Transaction::parse)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Рядків у файлі: " + rawLines.size()
                + ", унікальних записів: " + uniqueTransactions.size());

        Map<String, DoubleSummaryStatistics> byCategory = uniqueTransactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        TreeMap::new,
                        Collectors.summarizingDouble(Transaction::getAmount)
                ));

        System.out.println("Категорії (кількість, сума витрат):");
        byCategory.forEach((cat, stats) ->
                System.out.printf("%s %d %.2f%n", cat, stats.getCount(), stats.getSum()));

        List<Transaction> top5 = uniqueTransactions.stream()
                .sorted(Comparator.comparingDouble(Transaction::getAmount)
                        .reversed()
                        .thenComparing(Transaction::getId))
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("Топ-5 за сумою:");
        top5.forEach(t -> System.out.printf("%.2f %s %s%n",
                t.getAmount(), t.getId(), t.getCategory()));

        String searchResult = uniqueTransactions.stream()
                .filter(t -> t.getId().equals(searchId))
                .findFirst()
                .map(t -> String.format("%s, %.2f (%s)",
                        t.getCategory(), t.getAmount(), t.getDate()))
                .orElse("не знайдено");

        System.out.println("Пошук " + searchId + ": " + searchResult);
    }
}
