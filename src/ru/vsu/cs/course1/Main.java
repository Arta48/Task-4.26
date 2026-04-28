package ru.vsu.cs.course1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Пример использования сортировки
        Integer[] numbers = {99, 42, 15, 77, 8, 34, 100};
        int from = 1;
        int to = 5;

        System.out.println("Исходный массив:");
        System.out.println(Arrays.toString(numbers));
        System.out.println("Значение from: " + from + ", to: " + to);
        HeapSorter.sort(numbers, 1, 5);
        System.out.println("Отсортированный массив:");
        System.out.println(Arrays.toString(numbers));

        // Вводные данные
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nВведите элементы массива:");
        String inputLine = scanner.nextLine().trim();

        // Разбиваем строку на массив строк по пробелам
        String[] stringElements = inputLine.split("\\s+");

        // Флаг для автоопределения типа данных
        boolean isNumeric = true;
        Integer[] inputNumbers = new Integer[stringElements.length];

        // Пытаемся преобразовать строки в числа
        for (int i = 0; i < stringElements.length; i++) {
            try {
                inputNumbers[i] = Integer.parseInt(stringElements[i]);
            } catch (NumberFormatException e) {
                // Если хоть один элемент не число, значит это строковый массив
                isNumeric = false;
                break;
            }
        }

        System.out.print("Введите индекс from (включительно): ");
        int inputFrom = scanner.nextInt();

        System.out.print("Введите индекс to (не включительно): ");
        int inputTo = scanner.nextInt();

        System.out.println("\nИсходный массив:");
        if (isNumeric) {
            System.out.println(Arrays.toString(inputNumbers));
        } else {
            System.out.println(Arrays.toString(stringElements));
        }

        try {
            if (isNumeric) {
                HeapSorter.sort(inputNumbers, inputFrom, inputTo);
            } else {
                HeapSorter.sort(stringElements, inputFrom, inputTo);
            }

            System.out.println("Отсортированный массив:");
            if (isNumeric) {
                System.out.println(Arrays.toString(inputNumbers));
            } else {
                System.out.println(Arrays.toString(stringElements));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка сортировки: " + e.getMessage());
        }

        scanner.close();
    }
}
