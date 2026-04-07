package org.example.command.imp;

import org.example.command.Command;

public class ExitCommand implements Command {
    @Override
    public void execute(String[] args) {
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
