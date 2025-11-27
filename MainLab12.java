package lab12;

import java.time.LocalDate;
import java.util.List;

public class MainLab12 {
    public static void main(String[] args) {
        Library library = new Library();

        // Авторы
        Author a1 = new Author(1, "Иван Иванов");
        Author a2 = new Author(2, "Пётр Петров");

        // Книги
        Book b1 = new Book(1, "Введение в UML", a1);
        Book b2 = new Book(2, "Продвинутое проектирование", a2);
        Book b3 = new Book(3, "UML на практике", a1);

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Читатели
        Member m1 = new Member(1, "Студент А", 1001);
        Member m2 = new Member(2, "Студент Б", 1002);
        library.registerMember(m1);
        library.registerMember(m2);

        // Выдача книги
        LocalDate today = LocalDate.now();
        LocalDate due = today.plusWeeks(2);
        library.loanBook(1, 1, today, due).ifPresent(l -> System.out.println("Loan created: " + l));

        // Попытка выдать ту же книгу другому — не получится
        if (!library.loanBook(1, 2, today, due).isPresent()) {
            System.out.println("Книга 1 уже выдана, выдача отказана для member 2");
        }

        // Поиск по автору
        List<Book> byAuthor = library.searchByAuthor("Иван");
        System.out.println("Книги автора 'Иван': " + byAuthor);

        // Возврат
        library.getLoans().stream().findFirst().ifPresent(ln -> {
            boolean ok = library.returnLoan(ln.getId());
            System.out.println("Returned loan " + ln.getId() + ": " + ok);
        });

        // Сохранение и загрузка демонстрация
        try {
            String fname = "library.dat";
            library.saveToFile(fname);
            System.out.println("Library saved to " + fname);
            Library loaded = Library.loadFromFile(fname);
            System.out.println("Loaded library books: " + loaded.getBooks());
        } catch (Exception ex) {
            System.err.println("Ошибка сохранения/загрузки: " + ex.getMessage());
            ex.printStackTrace();
        }

        System.out.println("--- Demo finished ---");
    }
}
