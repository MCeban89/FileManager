package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MvCommand implements Command {
    private final FileUtils fileUtils;

    public MvCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    public void execute(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: mv <path> [<path>]");
            return;
        }

        Path tempSource = Paths.get(args[0]);
        Path source = tempSource.isAbsolute()
                ? tempSource
                : fileUtils.getCurrentDir().resolve(tempSource);

        Path tempDestination = Paths.get(args[1]);
        Path destination = tempDestination.isAbsolute()
                ? tempDestination
                : fileUtils.getCurrentDir().resolve(args[1]);

        if(!Files.exists(source)) {
            System.out.println("Source file does not exist");
            return;
        }

        if(Files.isDirectory(destination)) {
           destination = destination.resolve(source.getFileName());
        }

        try {
            Files.move(source, destination);
        }catch(IOException e) {
            System.out.println("Error while moving source file "+ e.getMessage());
        }

    }

}
