package lekton.library.service;

import lekton.library.dto.BookDto;
import lekton.library.models.Book;
import lekton.library.repositories.Repository;
import java.util.*;

public class BookService implements Service {
    private final Repository repository;

    public BookService(Repository bookingRepository) {
        this.repository = bookingRepository;
    }

    public void addBook(String title, String author, String year) {
        BookDto bookDto = new BookDto();
        bookDto.setTitle(title);
        bookDto.setAuthor(author);
        bookDto.setYear(Integer.parseInt(year));
        repository.save(bookDto);
    }

    public Book removeBook(String bookId) {
        return repository.delete(Long.parseLong(bookId));
    }

    public List<Book> getBooks() {
        return repository.showAll();
    }

    public List<Book> getBooksByTitle() {
        return repository.showSortedByTitle();
    }

    public List<Book> getBooksByAuthor() {
        return repository.showSortedByAuthor();
    }

    public List<Book> getBooksByYear() {
        return repository.showSortedByYear();
    }

    public List<Book> findBooks(String request) {
        return repository.find(request.toLowerCase());
    }

    public int showTotalStats(){
        return repository.statsTotal();
    }

    public Book showOldestStats(){
        return repository.statsOldest();
    }

    public Book showNewestStats(){
        return repository.statsNewest();
    }

    public Map<String, Long> showTopStats(){
        return repository.statsTop();
    }
}
