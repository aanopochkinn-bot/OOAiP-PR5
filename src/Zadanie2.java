import java.util.Comparator;

// ПР5, задание 2: класс SortingStudentsByGPA (Comparator) и быстрая сортировка
// студентов по итоговому баллу по убыванию.
public class Zadanie2 {

    static class Student {
        String name;
        double gpa;   // итоговый балл

        Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
        }

        public String toString() {
            return name + " – " + gpa;
        }
    }

    // Comparator – «судья», который говорит, кто из двух студентов должен стоять раньше.
    static class SortingStudentsByGPA implements Comparator<Student> {
        public int compare(Student a, Student b) {
            // b и a переставлены местами – так получается порядок по убыванию
            return Double.compare(b.gpa, a.gpa);
        }
    }

    // Быстрая сортировка: выбираем опорный элемент, слева собираем тех, кто
    // должен стоять раньше него, справа – остальных, и повторяем для каждой части.
    static void quickSort(Student[] a, int low, int high, Comparator<Student> c) {
        if (low >= high) return;               // часть из 0 или 1 элемента уже отсортирована
        Student pivot = a[high];               // опорный элемент – последний
        int i = low;                           // граница «левой» части
        for (int j = low; j < high; j++) {
            if (c.compare(a[j], pivot) < 0) {  // a[j] должен стоять раньше опорного
                Student t = a[i]; a[i] = a[j]; a[j] = t;
                i++;
            }
        }
        Student t = a[i]; a[i] = a[high]; a[high] = t;  // ставим опорный на его место
        quickSort(a, low, i - 1, c);
        quickSort(a, i + 1, high, c);
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student("Иванов", 4.2),
                new Student("Петрова", 4.9),
                new Student("Сидоров", 3.7),
                new Student("Кузнецова", 4.5),
                new Student("Смирнов", 3.9)
        };
        quickSort(students, 0, students.length - 1, new SortingStudentsByGPA());

        System.out.println("Студенты по убыванию балла:");
        for (Student s : students) System.out.println(s);
    }
}
