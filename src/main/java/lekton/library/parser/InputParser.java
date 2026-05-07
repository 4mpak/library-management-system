package lekton.library.parser;

import lekton.library.models.Request;

public interface InputParser
{
    Request parse(String _command);
}
