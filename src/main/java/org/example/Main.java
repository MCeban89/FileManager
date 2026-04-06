package org.example;

import org.example.command.imp.CdCommand;
import org.example.command.Command;
import org.example.core.FileUtils;
import org.example.command.imp.LsCommand;
import org.example.parser.CommandParser;
import org.example.parser.ParsedCommand;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        System.out.println("Hello, File Manager!");

        //File utils
        FileUtils fileUtils = new FileUtils("/Users");

        //map for commands
        Map<String, Command> commands = new HashMap<>();
        commands.put("ls",new LsCommand(fileUtils));
        commands.put("cd", new CdCommand(fileUtils));

        CommandParser commandParser = new CommandParser();

        while(true) {

            Scanner scanner = new Scanner(System.in);

            String input = scanner.nextLine();

            ParsedCommand parsedCommand = commandParser.parse(input);

            Command cmd = commands.get(parsedCommand.getName());
            cmd.execute(parsedCommand.getArgs());

        }
    }
}