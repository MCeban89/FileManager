package org.example;

import org.example.command.Command;
import org.example.core.FileUtils;
import org.example.parser.CommandParser;
import org.example.core.CommandRegistry;
import org.example.parser.ParsedCommand;

import java.util.Map;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        System.out.println("Hello, File Manager!");

        //File utils
        FileUtils fileUtils = new FileUtils("/Users");
        //Scanner
        Scanner scanner = new Scanner(System.in);
        //map for commands
        Map<String, Command> commands = CommandRegistry.getCommands(fileUtils);
        CommandParser commandParser = new CommandParser();



        while(true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            ParsedCommand parsedCommand = commandParser.parse(input);

            Command cmd = commands.get(parsedCommand.getName());
            if(cmd == null) {
                System.out.println("Unknown command");
                continue;
            }
            cmd.execute(parsedCommand.getArgs());
        }

    }
}