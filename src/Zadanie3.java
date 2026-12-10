import java.util.Arrays;

// ПР5, задание 3: объединяем два списка студентов в один и сортируем
// по фамилии сортировкой слиянием.
public class Zadanie3 {

    // Сортировка слиянием: делим массив пополам, сортируем каждую половину
    // (тем же способом) и сливаем две отсортированные половины в одну.
    static void mergeSort(String[] a) {
        if (a.length < 2) return;                          // 0 или 1 элемент – уже отсортировано
        int mid = a.length / 2;
        String[] left = Arrays.copyOfRange(a, 0, mid);
        String[] right = Arrays.copyOfRange(a, mid, a.length);
        mergeSort(left);
        mergeSort(right);
        merge(a, left, right);
    }

    // Слияние: каждый раз берём меньший из первых элементов двух половин.
    static void merge(String[] result, String[] left, String[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) <= 0) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) result[k++] = left[i++];   // остаток левой половины
        while (j < right.length) result[k++] = right[j++]; // остаток правой половины
    }

    public static void main(String[] args) {
        String[] group1 = {"Сидоров", "Антонова", "Морозов"};
        String[] group2 = {"Белов", "Яковлева", "Ефимов", "Карпова"};

        // объединяем два списка в один массив
        String[] all = new String[group1.length + group2.length];
        for (int i = 0; i < group1.length; i++) all[i] = group1[i];
        for (int i = 0; i < group2.length; i++) all[group1.length + i] = group2[i];

        System.out.println("Объединённый список: " + Arrays.toString(all));
        mergeSort(all);
        System.out.println("После сортировки:    " + Arrays.toString(all));
    }
}
