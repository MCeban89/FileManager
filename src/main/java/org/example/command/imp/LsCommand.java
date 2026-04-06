package org.example.command.imp;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class LsCommand implements Command {
    private FileUtils fileUtils;

    public LsCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    public void execute(String[] args) {

        Path folder;
        if (args.length==0 )
             folder = fileUtils.getCurrentDir();
        else
             folder = Paths.get(args[0]);


        try (Stream<Path> paths = Files.list(folder)) {
            paths.forEach(System.out::println);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



}
