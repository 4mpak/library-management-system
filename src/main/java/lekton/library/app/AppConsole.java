package lekton.library.app;

import lekton.library.exceptions.BookNotFoundException;
import lekton.library.exceptions.DuplicateBookException;
import lekton.library.exceptions.UnknownCommandException;
import lekton.library.models.Book;
import lekton.library.models.Request;
import lekton.library.parser.InputParser;
import lekton.library.service.Service;
import java.util.List;
import java.util.Scanner;

public class AppConsole {
    private final InputParser parser;
    private final Service service;

    public AppConsole(InputParser commandParser, Service bookService) {
        parser = commandParser;
        service = bookService;
    }

    private void bookPrint(Book book) {
        System.out.println("ID: " + book.getId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Year: " + book.getYear());

    }

    private void bookPrint(List<Book> books) {
        for (Book book : books){
            bookPrint(book);
        }
    }

    public void run(){
        Scanner scanner = new Scanner(System.in);
        boolean quit = false;

        while (!quit){
            System.out.print("Enter the command: ");

            String input = scanner.nextLine();
            if (input.isBlank()){
                System.out.println("Invalid command");
                continue;
            }
            Request request;
            String[] arg;

            try {
                request = parser.parse(input);
                arg = request.getArguments();
            }
            catch (UnknownCommandException e) {
                System.out.println(e.getMessage());
                continue;
            }

            switch (request.getType())
            {
                case ADD :
                    commandAdd(arg);
                    break;

                case REMOVE :
                    commandRemove(arg);
                    break;

                case LIST :
                    commandList(arg);
                    break;

                case FIND :
                    commandFind(arg);
                    break;

                case STATS :
                    commandStats(arg);
                    break;

                case EXIT:
                    quit = true;
                    break;
            }
        }
    }

    private void commandAdd(String[] arg){
        if (arg.length < 3){
            System.out.println("You haven't entered enough information");
        }
        else if (arg.length > 3){
            System.out.println("You have entered too many information");
        }
        else if (arg[0].isBlank() || arg[1].isBlank() || arg[2].isBlank()) {
            System.out.println("Title, author and year cannot be empty");
        }
        else {
            try {
                service.addBook(arg[0], arg[1], arg[2]);
            } catch (NumberFormatException e) {
                System.out.println("Year must be a number");
            } catch (DuplicateBookException e) {
                System.out.println("Add error: " + e.getMessage());
            }
        }
    }

    private void commandRemove(String[] arg){
        if (arg.length == 0){
            System.out.println("You haven't entered book ID");
        }
        else if (arg.length > 1){
            System.out.println("Invalid book ID");
        }
        else {
            try {
                Book deletedBook = service.removeBook(arg[0]);
                System.out.println("You deleted the book: ");
                bookPrint(deletedBook);
            }
            catch (NumberFormatException e) {
                System.out.println("Book ID must be a number");
            }
            catch (BookNotFoundException e) {
                System.out.println("Remove error: " + e.getMessage());
            }
        }
    }

    private void commandList(String[] arg){
        List<Book> books;
        if (arg.length == 0){
            books = service.getBooks();
        }
        else if (arg[0].equals("title")){
            books = service.getBooksByTitle();
        }
        else if (arg[0].equals("author")){
            books = service.getBooksByAuthor();
        }
        else if (arg[0].equals("year")){
            books = service.getBooksByYear();
        }
        else {
            System.out.println("You can only sort by title, author, year");
            return;
        }
        bookPrint(books);
    }

    private void commandFind(String[] arg){
        List<Book> books;
        if (arg.length == 0){
            System.out.println("You haven't entered enough information");
        }
        else if (arg.length > 1){
            System.out.println("You have entered too many information");
        }
        else if (arg[0].isBlank()) {
            System.out.println("Title or author cannot be empty");
        }
        else {
            books = service.findBooks(arg[0]);
            if (books.isEmpty()){
                System.out.println("Books not found");
            }
            else {
                bookPrint(books);
            }
        }
    }

    private void commandStats(String[] arg){
        if (arg.length == 0){
            int totalQuantity = service.showTotalStats();
            if (totalQuantity == 0) {
                System.out.println("Library is empty");
                return;
            }
            System.out.println("Total number of books: " + totalQuantity);

            Book oldestBook = service.showOldestStats();
            System.out.println("The oldest book: ");
            bookPrint(oldestBook);

            Book newestBook = service.showNewestStats();
            System.out.println("The newest book: ");
            bookPrint(newestBook);

            System.out.println("Top 3 authors by number of books: ");
            service.showTopStats().forEach((author, count) -> System.out.println("Author: " + author + ", books: " + count));
        }
        else {
            System.out.println("Invalid command");
        }
    }
}
