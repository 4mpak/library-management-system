package lekton.library.repositories;

import lekton.library.dto.BookDto;
import lekton.library.models.Book;
import java.util.*;

public interface Repository
{
    void save(BookDto dto);

    Book delete(long id);

    List<Book> showAll();

    List<Book> showSortedByTitle();

    List<Book> showSortedByAuthor();

    List<Book> showSortedByYear();

    List<Book> find(String request);

    int statsTotal();

    Book statsOldest();

    Book statsNewest();

    Map<String, Long> statsTop();
}
