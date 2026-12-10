// ПР5, задание 1: массив студентов сортируем по номеру (iDNumber) вставками.
public class Zadanie1 {

    static class Student {
        int iDNumber;   // номер студента
        String name;    // фамилия и имя

        Student(int iDNumber, String name) {
            this.iDNumber = iDNumber;
            this.name = name;
        }

        public String toString() {
            return iDNumber + " " + name;
        }
    }

    // Сортировка вставками: берём очередного студента и сдвигаем вправо
    // всех стоящих левее с бОльшим номером, пока не найдём ему место.
    static void insertionSort(Student[] a) {
        for (int i = 1; i < a.length; i++) {
            Student key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].iDNumber > key.iDNumber) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(305, "Иванов Иван"),
                new Student(112, "Петрова Анна"),
                new Student(478, "Сидоров Олег"),
                new Student(209, "Кузнецова Мария"),
                new Student(150, "Смирнов Павел")
        };
        System.out.println("До сортировки:");
        for (Student s : students) System.out.println(s);

        insertionSort(students);

        System.out.println("После сортировки по iDNumber:");
        for (Student s : students) System.out.println(s);
    }
}
