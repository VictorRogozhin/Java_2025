/**
 * Демонстрация работы с массивами и классом Arrays
 *
 * @author Viktor
 * @version 1.0
 * @since 2024
 */
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;

class ArraysDemo {

    /**
     * Практика #2 - Демонстрация методов класса Arrays и ArrayList
     */
    private static void practice2() {
        System.out.println("=== Практика #2 - Методы Arrays и ArrayList ===");

        // Создаем тестовые массивы
        int[] arr1 = {3, 1, 4, 1, 5, 9, 2, 6};
        int[] arr2 = {3, 1, 4, 1, 5, 9, 2, 6};
        int[] arr3 = {1, 2, 3, 4, 5};

        // 1. Метод toString()
        System.out.println("1. Arrays.toString():");
        System.out.println("arr1: " + Arrays.toString(arr1));
        System.out.println("arr2: " + Arrays.toString(arr2));
        System.out.println("arr3: " + Arrays.toString(arr3));

        // 2. Метод equals()
        System.out.println("\n2. Arrays.equals():");
        System.out.println("arr1.equals(arr2): " + arr1.equals(arr2)); // false - сравниваются ссылки
        System.out.println("Arrays.equals(arr1, arr2): " + Arrays.equals(arr1, arr2)); // true - сравниваются содержимое
        System.out.println("Arrays.equals(arr1, arr3): " + Arrays.equals(arr1, arr3)); // false

        // 3. Метод sort()
        System.out.println("\n3. Arrays.sort():");
        int[] sortedArr = arr1.clone(); // создаем копию для сортировки
        System.out.println("До сортировки: " + Arrays.toString(sortedArr));
        Arrays.sort(sortedArr);
        System.out.println("После сортировки: " + Arrays.toString(sortedArr));

        // 4. Метод binarySearch() (требует отсортированный массив)
        System.out.println("\n4. Arrays.binarySearch():");
        int index = Arrays.binarySearch(sortedArr, 5);
        System.out.println("Индекс числа 5 в отсортированном массиве: " + index);
        index = Arrays.binarySearch(sortedArr, 7); // числа нет в массиве
        System.out.println("Индекс числа 7 (отсутствует): " + index);

        // 5. Метод compare() (появился в Java 9)
        System.out.println("\n5. Arrays.compare():");
        int[] arrA = {1, 2, 3};
        int[] arrB = {1, 2, 4};
        int[] arrC = {1, 2, 3};

        System.out.println("compare(arrA, arrB): " + Arrays.compare(arrA, arrB)); // отрицательное - arrA < arrB
        System.out.println("compare(arrB, arrA): " + Arrays.compare(arrB, arrA)); // положительное - arrB > arrA
        System.out.println("compare(arrA, arrC): " + Arrays.compare(arrA, arrC)); // 0 - массивы равны

        // Демонстрация ArrayList
        System.out.println("\n6. ArrayList демонстрация:");
        ArrayList<String> list = new ArrayList<>();
        list.add("Яблоко");
        list.add("Банан");
        list.add("Апельсин");

        System.out.println("ArrayList: " + list.toString());
        System.out.println("Размер: " + list.size());
        System.out.println("Содержит 'Банан': " + list.contains("Банан"));

        // Сортировка ArrayList
        list.sort(String::compareTo);
        System.out.println("Отсортированный ArrayList: " + list.toString());

        // Бинарный поиск в ArrayList (требует отсортированный список)
        int listIndex = Collections.binarySearch(list, "Банан");
        System.out.println("Индекс 'Банан' в отсортированном списке: " + listIndex);
    }

    /**
     * Демонстрация многомерных массивов
     */
    private static void demonstrateMultiDimensional() {
        System.out.println("\n=== Многомерные массивы ===");

        // Двумерный массив
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Двумерный массив:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Неправильный многомерный массив
        int[][] jaggedArray = {
                {1},
                {2, 3},
                {4, 5, 6},
                {7, 8, 9, 10}
        };

        System.out.println("\nНеправильный массив:");
        for (int i = 0; i < jaggedArray.length; i++) {
            System.out.println("Строка " + i + ": " + Arrays.toString(jaggedArray[i]));
        }

        // Доступ к элементу a2[2][1] из примера
        System.out.println("\nЭлемент jaggedArray[2][1] = " + jaggedArray[2][1]); // Должно быть 5
    }

    /**
     * Главный метод программы
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        practice2();
        demonstrateMultiDimensional();
    }
}