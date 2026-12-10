package com.example;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("=== Конвертер об'єму (ml, l, m3, gal) ===");

        while (true) {
            System.out.print("Значення (0 для виходу): ");
            if (!scanner.hasNextDouble()) {
                String bad = scanner.next();
                System.out.println("-> Помилка: \"" + bad + "\" не є числом. Спробуйте ще раз.");
                continue;
            }
            double value = scanner.nextDouble();
            if (value == 0) {
                System.out.println("-> Вихід. Дякуємо за використання!");
                break;
            }

            System.out.print("З (ml/l/m3/gal): ");
            String from = scanner.next().toLowerCase();
            System.out.print("У (ml/l/m3/gal): ");
            String to = scanner.next().toLowerCase();

            double inLiters = toLiters(value, from);
            if (inLiters < 0) {
                System.out.println("-> Помилка: невідома одиниця \"" + from + "\".");
                continue;
            }

            double result = fromLiters(inLiters, to);
            if (result < 0) {
                System.out.println("-> Помилка: невідома одиниця \"" + to + "\".");
                continue;
            }

            System.out.printf("-> %.4f %s = %.4f %s%n", value, from, result, to);
        }
    }

    private static double toLiters(double value, String unit) {
        switch (unit) {
            case "ml":
                return value / 1000.0;
            case "l":
                return value;
            case "m3":
                return value * 1000.0;
            case "gal":
                return value * 3.785411784;
            default:
                return -1;
        }
    }

    private static double fromLiters(double liters, String unit) {
        switch (unit) {
            case "ml":
                return liters * 1000.0;
            case "l":
                return liters;
            case "m3":
                return liters / 1000.0;
            case "gal":
                return liters / 3.785411784;
            default:
                return -1;
        }
    }
}
