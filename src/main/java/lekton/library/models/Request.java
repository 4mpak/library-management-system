package lekton.library.models;

import lekton.library.enums.CommandType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Request {
    private CommandType type;
    private String[] arguments;
}
