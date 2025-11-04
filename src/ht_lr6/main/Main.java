package ht_lr6.main;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RedBlackTree rbt = new RedBlackTree();
        boolean running = true;
        while (running) {
            rbt.printTree();
            printMenu();
            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    addSingleNumber(scanner, rbt);
                    break;
                case "2":
                    doSearch(scanner, rbt);
                    break;
                case "3":
                    doDelete(scanner, rbt);
                    break;
                case "4":
                    addRandomArray(scanner, rbt);
                    break;
                case "5":
                    addSortedArray(scanner, rbt);
                    break;
                case "0":
                    running = false;
                    System.out.println("Завершення роботи...");
                    break;
                default:
                    System.out.println("[Помилка] Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- МЕНЮ ---");
        System.out.println("1. Додати вузол");
        System.out.println("2. Знайти вузол");
        System.out.println("3. Видалити вузол");
        System.out.println("4. Наповнити масивом (випадковий порядок)");
        System.out.println("5. Наповнити масивом (впорядкований)");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }

    private static void addSingleNumber(Scanner scanner, RedBlackTree rbt) {
        System.out.print("Введіть число для додавання: ");
        try {
            int num = Integer.parseInt(scanner.nextLine());
            rbt.insert(num);
        } catch (NumberFormatException e) {
            System.out.println("[Помилка] Потрібно ввести число.");
        }
    }

    private static void doSearch(Scanner scanner, RedBlackTree rbt) {
        System.out.print("Введіть число для пошуку: ");
        try {
            int num = Integer.parseInt(scanner.nextLine());
            Node result = rbt.searchTree(num);
            if (rbt.isTNULL(result)) {
                System.out.println("[Результат] Вузол " + num + " не знайдено.");
            }
        } catch (NumberFormatException e) {
            System.out.println("[Помилка] Потрібно ввести число.");
        }
    }

    private static void doDelete(Scanner scanner, RedBlackTree rbt) {
        System.out.print("Введіть число для видалення: ");
        try {
            int num = Integer.parseInt(scanner.nextLine());
            rbt.delete(num);
        } catch (NumberFormatException e) {
            System.out.println("[Помилка] Потрібно ввести число.");
        }
    }

    private static void addRandomArray(Scanner scanner, RedBlackTree rbt) {
        System.out.print("Введіть розмір масиву: ");
        try {
            int size = Integer.parseInt(scanner.nextLine());
            if (size <= 0) {
                System.out.println("[Помилка] Розмір має бути додатним.");
                return;
            }
            Random rand = new Random();
            int[] arr = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = rand.nextInt(100);
            }
            System.out.println("Згенерований масив випадкових чисел:");
            System.out.println(Arrays.toString(arr));
            for (int num : arr) {
                rbt.insert(num);
            }
            System.out.println("[Система] Всі числа з масиву додано.");
        } catch (NumberFormatException e) {
            System.out.println("[Помилка] Потрібно ввести число.");
        }
    }

    private static void addSortedArray(Scanner scanner, RedBlackTree rbt) {
        System.out.print("Введіть розмір масиву: ");
        try {
            int size = Integer.parseInt(scanner.nextLine());
            if (size <= 0) {
                System.out.println("[Помилка] Розмір має бути додатним.");
                return;
            }
            Random rand = new Random();
            int[] arr = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = rand.nextInt(100);
            }
            Arrays.sort(arr);
            System.out.println("Відсортований масив випадкових чисел:");
            System.out.println(Arrays.toString(arr));
            for (int num : arr) {
                rbt.insert(num);
            }
            System.out.println("[Система] Всі числа з масиву додано.");
        } catch (NumberFormatException e) {
            System.out.println("[Помилка] Потрібно ввести число.");
        }
    }
}