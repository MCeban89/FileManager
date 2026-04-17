package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CatCommand implements Command {
    private final FileUtils fileUtils;

    public CatCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args){
        if(args.length == 0){
            System.out.println("please enter the name of the file you want to cat");
            return;
        }

        Path tempPath = Paths.get(args[0]);
        Path file = tempPath.isAbsolute()
                ? tempPath
                :fileUtils.getCurrentDir().resolve(tempPath);

        if(!Files.exists(file)){
            System.out.println("file does not exist");
            return;
        }

        if(Files.isDirectory(file)){
            System.out.println("file is a directory");
            return;
        }

        try{
            Files.readAllLines(file).forEach(System.out::println);
        }catch (IOException e){
            System.out.println("error reading file" + e.getMessage());
        }


    }
}
