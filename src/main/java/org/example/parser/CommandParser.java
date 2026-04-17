package org.example.parser;

public class CommandParser {

    public ParsedCommand parse(String input) {
        input = input.trim();

        String[] parts = input.split("\\s+");

        String commandName = parts[0]; // prima parte este comanda
        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length); // restul sunt argumentele

        return new ParsedCommand(commandName, args);
    }
}
