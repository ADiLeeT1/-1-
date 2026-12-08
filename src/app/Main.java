package app;

import model.Author;
import model.Book;
import model.Librarian;
import service.AuthService;
import service.BookService;
import service.LoanService;

public class Main {

    public static void main(String[] args) {
        AuthService authService = new AuthService();
        BookService bookService = new BookService();
        LoanService loanService = new LoanService();

        Librarian librarian = new Librarian(1, "Айгуль", "admin", "admin");
        authService.addUser(librarian);

        Author abai = new Author(1, "Абай Кунанбаев", "Казахстан");
        Author tolstoy = new Author(2, "Лев Толстой", "Россия");
        Author orwell = new Author(3, "Джордж Оруэлл", "Великобритания");

        bookService.addBook(new Book(1, "Слова назидания", abai));
        bookService.addBook(new Book(2, "Война и мир", tolstoy));
        bookService.addBook(new Book(3, "Анна Каренина", tolstoy));
        bookService.addBook(new Book(4, "1984", orwell));
        bookService.addBook(new Book(5, "Скотный двор", orwell));

        LibraryApp app = new LibraryApp(authService, bookService, loanService, librarian);
        app.run();
    }
}
