package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;

public class TouchCommand implements Command {
    private final FileUtils fileUtils;

    public TouchCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0) {
            System.out.println("Please enter the path to the file you would like to touch");
            return;
        }

        String input = args[0];
        Path tempPath = Paths.get(input);
        Path file = tempPath.isAbsolute()
                ? tempPath
                : fileUtils.getCurrentDir().resolve(input);


        try{
            if(Files.exists(file)) {
                Files.setLastModifiedTime(file, FileTime.fromMillis(System.currentTimeMillis()));
            } else {
                Files.createFile(file);
            }
        }catch(IOException e){
            System.out.println("Could not create file"+e.getMessage());
        }

    }
}
