package lekton.library.repositories;

import lekton.library.dto.BookDto;
import lekton.library.exceptions.DuplicateBookException;
import lekton.library.models.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BookRepositoryTest {

    private BookRepository repository;
    @BeforeEach
    void createRepository() {
        repository = new BookRepository();
    }

    @Test
    void addBook_success() {
        BookDto dto = new BookDto();
        dto.setTitle("The Hunger Games");
        dto.setAuthor("Suzanne Collins");
        dto.setYear(2008);

        repository.save(dto);
        List<Book> books = repository.showAll();

        assertEquals(1, books.size());
        Book savedBook = books.getFirst();

        assertEquals(1, savedBook.getId());
        assertEquals("The Hunger Games", savedBook.getTitle());
        assertEquals("Suzanne Collins", savedBook.getAuthor());
        assertEquals(2008, savedBook.getYear());
    }

    @Test
    void addDuplicateBook_exception() {
        BookDto dto = new BookDto();
        dto.setTitle("The Hunger Games");
        dto.setAuthor("Suzanne Collins");
        dto.setYear(2008);

        repository.save(dto);

        DuplicateBookException exception = assertThrows(DuplicateBookException.class, () -> repository.save(dto));
        assertEquals("Duplicates aren't allowed", exception.getMessage());
    }

    @Test
    void removeBook_success() {
        BookDto dto = new BookDto();
        dto.setTitle("Catching Fire");
        dto.setAuthor("Suzanne Collins");
        dto.setYear(2009);

        repository.save(dto);
        Book removedBook = repository.delete(1);

        assertEquals(2009, removedBook.getYear());
        assertTrue(repository.showAll().isEmpty());
    }
}