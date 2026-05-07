package lekton.library.service;

import lekton.library.models.Book;
import java.util.List;
import java.util.Map;

public interface Service
{
    void addBook(String title, String author, String year);

    Book removeBook(String bookId);

    List<Book> getBooks();

    List<Book> getBooksByTitle();

    List<Book> getBooksByAuthor();

    List<Book> getBooksByYear();

    List<Book> findBooks(String request);

    int showTotalStats();

    Book showOldestStats();

    Book showNewestStats();

    Map<String, Long> showTopStats();
}
