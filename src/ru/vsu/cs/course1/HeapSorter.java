package ru.vsu.cs.course1;

public class HeapSorter {

    /**
     * Пирамидальная сортировка (Heap Sort) для подмассива.
     *
     * @param data массив для сортировки
     * @param from индекс начала диапазона (включительно)
     * @param to   индекс конца диапазона (не включительно)
     * @param <T>  тип элементов массива, поддерживающий сравнение
     */
    public static <T extends Comparable<T>> void sort(T[] data, int from, int to) {
        if (data == null) {
            return;
        }
        if (from < 0 || to > data.length || from > to) {
            throw new IllegalArgumentException("Некорректные индексы from и to");
        }

        // Количество элементов в сортируемом диапазоне
        int n = to - from;

        // Если в диапазоне 0 или 1 элемент, сортировка не требуется
        if (n <= 1) {
            return;
        }

        // Шаг 1: Построение сортирующего дерева (Max-Heap)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(data, n, i, from);
        }

        // Шаг 2: Извлечение элементов из кучи по одному
        for (int i = n - 1; i > 0; i--) {
            // Перемещаем текущий корень (максимальный элемент) в конец
            swap(data, from, from + i);

            // Восстанавливаем свойство Max-Heap на уменьшенной куче
            heapify(data, i, 0, from);
        }
    }

    /**
     * Метод для поддержания свойства Max-Heap.
     *
     * @param data      массив
     * @param heapSize  текущий логический размер кучи
     * @param i         логический индекс текущего узла
     * @param offset    смещение (from), для перевода логических индексов в реальные
     */
    private static <T extends Comparable<T>> void heapify(T[] data, int heapSize, int i, int offset) {
        int largest = i;             // Инициализируем наибольший элемент как корень
        int left = 2 * i + 1;        // Левый дочерний узел
        int right = 2 * i + 2;       // Правый дочерний узел

        // Если левый дочерний элемент больше корня
        if (left < heapSize && data[offset + left].compareTo(data[offset + largest]) > 0) {
            largest = left;
        }

        // Если правый дочерний элемент больше, чем самый большой на данный момент
        if (right < heapSize && data[offset + right].compareTo(data[offset + largest]) > 0) {
            largest = right;
        }

        // Если самый большой элемент не корень
        if (largest != i) {
            swap(data, offset + i, offset + largest);

            // Рекурсивно "просеиваем" затронутое поддерево
            heapify(data, heapSize, largest, offset);
        }
    }

    private static <T> void swap(T[] data, int i, int j) {
        T temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}
