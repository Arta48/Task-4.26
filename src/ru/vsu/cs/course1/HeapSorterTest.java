package ru.vsu.cs.course1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class HeapSorterTest {

    @Test
    @DisplayName("Должен сортировать весь массив целиком")
    void testSort_WholeArray() {
        Integer[] array = {12, 11, 13, 5, 6, 7};
        Integer[] expected = {5, 6, 7, 11, 12, 13};

        HeapSorter.sort(array, 0, array.length);

        assertArrayEquals(expected, array);
    }

    @Test
    @DisplayName("Должен сортировать только заданный диапазон, не трогая остальные элементы")
    void testSort_SubArray() {
        // Индексы:         0   1   2   3  4   5    6
        Integer[] array = {99, 42, 15, 77, 8, 34, 100};
        // Сортируем с индекса 1 по 5 (не включительно), то есть элементы: 42, 15, 77, 8
        // Ожидаемый результат для подмассива: 8, 15, 42, 77
        Integer[] expected = {99, 8, 15, 42, 77, 34, 100};

        HeapSorter.sort(array, 1, 5);

        assertArrayEquals(expected, array);
    }

    @Test
    @DisplayName("Должен корректно работать с массивом строк (Generics тест)")
    void testSort_StringsArray() {
        String[] array = {"Zebra", "Apple", "Mango", "Banana"};
        String[] expected = {"Apple", "Banana", "Mango", "Zebra"};

        HeapSorter.sort(array, 0, array.length);

        assertArrayEquals(expected, array);
    }

    @ParameterizedTest
    @MethodSource("arrayProvider")
    @DisplayName("Параметризованные тесты для разных состояний массивов")
    void testSort_Parameterized(Integer[] input, Integer[] expected) {
        HeapSorter.sort(input, 0, input.length);
        assertArrayEquals(expected, input);
    }

    static Stream<Arguments> arrayProvider() {
        return Stream.of(
                // Уже отсортированный массив
                Arguments.of(new Integer[] {1, 2, 3, 4, 5}, new Integer[] {1, 2, 3, 4, 5}),
                // Отсортированный в обратном порядке
                Arguments.of(new Integer[] {5, 4, 3, 2, 1}, new Integer[] {1, 2, 3, 4, 5}),
                // Массив из одного элемента
                Arguments.of(new Integer[] {42}, new Integer[] {42}),
                // Пустой массив
                Arguments.of(new Integer[] {}, new Integer[] {})
        );
    }
}
