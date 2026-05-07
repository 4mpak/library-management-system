package lekton.library.parser;

import lekton.library.enums.CommandType;
import lekton.library.exceptions.UnknownCommandException;
import lekton.library.models.Request;

public class CommandParser implements InputParser {
    public Request parse(String _command){
        Request request = new Request();

        String[] parts = _command.trim().split(" ", 2);
        try {
            request.setType(CommandType.valueOf(parts[0].toUpperCase()));
        }
        catch (IllegalArgumentException e) {
            throw new UnknownCommandException("Unknown command");
        }

        if (parts.length > 1){
            request.setArguments(parts[1].split(";"));
        }
        else {
            request.setArguments(new String[0]);
        }
        return request;
    }
}
