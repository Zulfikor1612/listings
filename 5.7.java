class QuickSort {

    static void sort(char items[]) {
        quicksort(items, 0, items.length - 1);
    } // sort(char)

    private static void quicksort(char items[], int left, int right) {
        int top, bottom;
        char comparand, value;

        top = left;   // первая позиция
        bottom = right; // последняя позиция
        // выбор компаранда — символ из середины массива
        comparand = items[(left + right) / 2];

        // разделение последовательности на две части
        do {
            while ((items[top] < comparand) & (top < right)) top++;
            while ((comparand < items[bottom]) & (bottom > left)) bottom--;

            if (top <= bottom) {
                value = items[top];
                items[top] = items[bottom];
                items[bottom] = value;
                top++;
                bottom--;
            }
        } while (top <= bottom);

        /*
        // Если закомментированный код включить в программу,
        // будет виден промежуточный результат сортировки
        if (((right + 1) - left) == items.length) {
            for (int i = 0; i < items.length; i++)
                System.out.print(items[i]);
            System.out.println();
        }
        */

        // рекурсивная сортировка первой части
        if (left < bottom) quicksort(items, left, bottom);
        // рекурсивная сортировка второй части
        if (top < right) quicksort(items, top, right);

    } // quicksort(char, left, right)

} // QuickSort class

class QuickSortDemo {

    public static void main(String[] args) {
        char seq[] = {'h', 'e', 'd', 'a', 'c', 'i'};
        QuickSort.sort(seq);
        for (int i = 0; i < seq.length; i++)
            System.out.print(seq[i]);
        System.out.println();
    }

}
class QuickSort {
    // Сортировка массива символов методом быстрой сортировки
    public static void sort(char[] items) {
        if (items == null || items.length == 0) return;
        quicksort(items, 0, items.length - 1);
    }

    private static void quicksort(char[] items, int left, int right) {
        int i = left;
        int j = right;
        char pivot = items[(left + right) / 2];

        while (i <= j) {
            while (items[i] < pivot) i++;
            while (items[j] > pivot) j--;
            if (i <= j) {
                char tmp = items[i];
                items[i] = items[j];
                items[j] = tmp;
                i++;
                j--;
            }
        }

        // Рекурсивная сортировка первой части
        if (left < j) quicksort(items, left, j);
        // Рекурсивная сортировка второй части
        if (i < right) quicksort(items, i, right);
    }
}

public class QuickSortDemo {
    public static void main(String[] args) {
        char seq[] = {'h', 'e', 'd', 'a', 'c', 'i'};

        System.out.print("Исходный порядок символов:");
        for (int i = 0; i < seq.length; i++)
            System.out.print(seq[i]);

        System.out.println();
        QuickSort.sort(seq);

        System.out.print("Сортированный порядок:");
        for (int i = 0; i < seq.length; i++)
            System.out.print(seq[i]);

        System.out.println();
    } // main(String[]) method
} // QuickSortDemo class

