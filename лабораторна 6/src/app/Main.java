package app;

import domain.Account;
import domain.Transaction;
import storage.Repository;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Repository<String, Account> accounts = new Repository<>();
        int accountLines = loadAccounts("v4_accounts.txt", accounts);
        System.out.println("Рахунки: рядків у файлі " + accountLines
                + ", записів у сховищі " + accounts.size());

        Account foundAcc = accounts.findByKey("UA423052993411168757250159348");
        System.out.println("Пошук UA423052993411168757250159348: "
                + (foundAcc != null ? foundAcc.getOwner() + ", " + foundAcc.getBalance() : "не знайдено"));
        Account missingAcc = accounts.findByKey("UA000000000000000000000000000");
        System.out.println("Пошук UA000000000000000000000000000: "
                + (missingAcc != null ? missingAcc.getOwner() : "не знайдено"));

        List<Account> sortedAccounts = accounts.getSorted(new Comparator<Account>() {
            @Override
            public int compare(Account a1, Account a2) {
                return Double.compare(a1.getBalance(), a2.getBalance());
            }
        });
        System.out.println("За балансом (" + sortedAccounts.size() + " записів):");
        for (int i = 0; i < Math.min(5, sortedAccounts.size()); i++) {
            Account a = sortedAccounts.get(i);
            System.out.printf("%.2f %s (%s)%n", a.getBalance(), a.getOwner(), a.getIban());
        }

        System.out.println();

        Repository<String, Transaction> transactions = new Repository<>();
        int txLines = loadTransactions("v4_transactions.txt", transactions);
        System.out.println("Транзакції: рядків у файлі " + txLines
                + ", записів у сховищі " + transactions.size());

        Transaction foundTx = transactions.findByKey("TX-422302");
        System.out.println("Пошук TX-422302: "
                + (foundTx != null ? foundTx.getAmount() + ", " + foundTx.getDate() : "не знайдено"));
        Transaction missingTx = transactions.findByKey("TX-000000");
        System.out.println("Пошук TX-000000: "
                + (missingTx != null ? missingTx.getId() : "не знайдено"));

        List<Transaction> sortedTx = transactions.getSorted(new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                return Double.compare(t1.getAmount(), t2.getAmount());
            }
        });
        System.out.println("За сумою транзакції (" + sortedTx.size() + " записів):");
        for (int i = 0; i < Math.min(5, sortedTx.size()); i++) {
            Transaction t = sortedTx.get(i);
            System.out.printf("%.2f %s (%s)%n", t.getAmount(), t.getId(), t.getDate());
        }

        int count = 0;
        for (Account a : accounts) {
            if (a != null) {
                count++;
            }
        }
        System.out.println("Обхід for-each (accounts): " + count);
    }

    private static int loadAccounts(String path, Repository<String, Account> repo) throws IOException {
        int lines = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                lines++;
                String[] parts = line.split(";");
                Account acc = new Account(parts[0], parts[1], Double.parseDouble(parts[2]));
                repo.add(acc.getIban(), acc);
            }
        }
        return lines;
    }

    private static int loadTransactions(String path, Repository<String, Transaction> repo) throws IOException {
        int lines = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                lines++;
                String[] parts = line.split(";");
                Transaction tx = new Transaction(
                        parts[0], parts[1], Double.parseDouble(parts[2]), LocalDate.parse(parts[3]));
                repo.add(tx.getId(), tx);
            }
        }
        return lines;
    }
}
