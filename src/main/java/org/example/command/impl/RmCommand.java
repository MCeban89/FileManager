package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RmCommand implements Command {
    private final FileUtils fileUtils;

    public RmCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0) {
            System.out.println("Please enter the path to the file you would like to remove");
            return;
        }

        String input = args[0];
        Path tempPath = Paths.get(input);
        Path file = tempPath.isAbsolute()
                ? tempPath
                : fileUtils.getCurrentDir().resolve(input);


       try{
           Files.delete(file);
       }catch (IOException e){
           System.out.println("Could not delete file" + e.getMessage());
       }
    }

}
