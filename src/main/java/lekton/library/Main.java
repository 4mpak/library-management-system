package lekton.library;

import lekton.library.app.AppConsole;
import lekton.library.parser.CommandParser;
import lekton.library.parser.InputParser;
import lekton.library.repositories.BookRepository;
import lekton.library.repositories.Repository;
import lekton.library.service.BookService;
import lekton.library.service.Service;

public class Main {
    public static void main(String[] args) {
        InputParser parser = new CommandParser();
        Repository repository = new BookRepository();
        Service service = new BookService(repository);
        AppConsole console = new AppConsole(parser, service);
        console.run();
    }
}
