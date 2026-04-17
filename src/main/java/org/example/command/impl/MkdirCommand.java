package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MkdirCommand implements Command {

    private final FileUtils fileUtils;

    public MkdirCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0) {
            System.out.println("Please enter the path to the folder you would like to create");
            return;
        }

        boolean createParents = false;
        String input;

        if(args[0].equals("-p")){
            createParents = true;
            if(args.length < 2) {
                System.out.println("mkdir: missing directory name after -p");
            }
            input = args[1];
        }else {
            input = args[0];
        }

        Path tempPath = Paths.get(input);
        Path folder = tempPath.isAbsolute()
                ? tempPath
                : fileUtils.getCurrentDir().resolve(tempPath);


        try{
            if(createParents) {
                Files.createDirectories(folder);
            }else {
                Files.createDirectory(folder);
            }
        }catch (IOException e){
            System.out.println("Error creating directory"+ e.getMessage());
        }
    }


}
