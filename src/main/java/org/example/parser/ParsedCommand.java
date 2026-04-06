package org.example.parser;

public class ParsedCommand {
    private String name;
    private String[] args;

    public ParsedCommand(String name, String[] args) {
        this.name = name;
        this.args = args;
    }

    public String getName() { return name; }
    public String[] getArgs() { return args; }
}