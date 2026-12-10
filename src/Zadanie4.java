// ПР5, задание 4: своя реализация интерфейса Comparable.
// Класс Book сам решает, какая книга «меньше» – та, у которой меньше страниц.
public class Zadanie4 {

    static class Book implements Comparable<Book> {
        String title;
        int pages;

        Book(String title, int pages) {
            this.title = title;
            this.pages = pages;
        }

        // < 0 – эта книга меньше, 0 – равны, > 0 – эта книга больше
        public int compareTo(Book other) {
            return this.pages - other.pages;
        }

        public String toString() {
            return title + " (" + pages + " стр.)";
        }
    }

    // Сортировка выбором из методички (листинг 9.1). Она принимает любые
    // Comparable-объекты: ей неважно, что сортировать, нужен только compareTo().
    static void selectionSort(Comparable[] list) {
        for (int index = 0; index < list.length - 1; index++) {
            int min = index;
            for (int scan = index + 1; scan < list.length; scan++) {
                if (list[scan].compareTo(list[min]) < 0) {
                    min = scan;
                }
            }
            Comparable temp = list[min];
            list[min] = list[index];
            list[index] = temp;
        }
    }

    public static void main(String[] args) {
        Book[] books = {
                new Book("Война и мир", 1225),
                new Book("Шинель", 48),
                new Book("Мастер и Маргарита", 480),
                new Book("Капитанская дочка", 160)
        };
        selectionSort(books);

        System.out.println("Книги по числу страниц:");
        for (Book b : books) System.out.println(b);
    }
}
