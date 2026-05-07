package lekton.library.repositories;

import lekton.library.dto.BookDto;
import lekton.library.exceptions.BookNotFoundException;
import lekton.library.exceptions.DuplicateBookException;
import lekton.library.models.Book;
import java.util.*;
import java.util.stream.Collectors;

public class BookRepository implements Repository {
    private Map<Long, Book> books = new LinkedHashMap<>();
    private long nextId = 1;

    public void save(BookDto dto) {
        boolean isDuplicate = books.values().stream().anyMatch(book ->
                book.getTitle().equalsIgnoreCase(dto.getTitle()) &&
                        book.getAuthor().equalsIgnoreCase(dto.getAuthor()));
        if (!isDuplicate) {
            Book newBook = new Book();
            newBook.setId(nextId);
            newBook.setTitle(dto.getTitle());
            newBook.setAuthor(dto.getAuthor());
            newBook.setYear(dto.getYear());

            books.put(newBook.getId(), newBook);
            nextId++;
        }
        else {
            throw new DuplicateBookException("Duplicates aren't allowed");
        }
    }

    public Book delete(long id) {
        if (!books.containsKey(id)) {
            throw new BookNotFoundException("Book with this ID doesn't exist");
        }
        Book book = books.get(id);
        books.remove(id);
        return book;
    }

    public List<Book> showAll(){
        return books.values().stream().toList();
    }

    public List<Book> showSortedByTitle(){
        List<Book> titleList = books.values().stream()
                .sorted(Comparator.comparing(Book::getTitle)).toList();
        return titleList;
    }

    public List<Book> showSortedByAuthor(){
        List<Book> authorList = books.values().stream()
                .sorted(Comparator.comparing(Book::getAuthor)).toList();
        return authorList;
    }

    public List<Book> showSortedByYear(){
        List<Book> yearList = books.values().stream()
                .sorted(Comparator.comparing(Book::getYear)).toList();
        return yearList;
    }

    public List<Book> find(String request){
        List<Book> foundBooks = new ArrayList<>();
        for (Book book : books.values()) {
            String lowerTitle = book.getTitle().toLowerCase();
            String lowerAuthor = book.getAuthor().toLowerCase();
            if (lowerTitle.contains(request) || lowerAuthor.contains(request)) {
                foundBooks.add(book);
            }
        }
        return foundBooks;
    }

    public int statsTotal() {
        return books.size();
    }

    public Book statsOldest() {
        Book oldestBook = books.values().stream().min(Comparator.comparing(Book::getYear)).get();
        return oldestBook;
    }

    public Book statsNewest() {
        Book newestBook = books.values().stream().max(Comparator.comparing(Book::getYear)).get();
        return newestBook;
    }

    public Map<String, Long> statsTop() {
        Map<String, Long> topAuthors = books.values().stream()
                .collect(Collectors.groupingBy(Book::getAuthor, Collectors.counting()));
        return topAuthors.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
    }
}
