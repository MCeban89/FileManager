package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class LsCommand implements Command {
    private final FileUtils fileUtils;

    public LsCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {

        Path folder;
        if (args.length==0 )
             folder = fileUtils.getCurrentDir();
        else {
            Path tempPath = Paths.get(args[0]);
            folder = tempPath.isAbsolute()
                    ? tempPath
                    : fileUtils.getCurrentDir().resolve(tempPath);
        }

        if(Files.notExists(folder)){
            System.out.println("ls: no such directory" + folder);
            return;
        }

        if(!Files.isDirectory(folder)){
            System.out.println("ls: not a directory" + folder);
            return;
        }

        try (Stream<Path> paths = Files.list(folder)) {
            paths.forEach(path -> {
                String name = path.getFileName().toString();
                if(Files.isDirectory(path)) {
                    System.out.println(name + "/");
                }else {
                    System.out.println(name);
                }
            });
        } catch (IOException e) {
            System.out.println("ls: cannot list " + folder);
        }
    }



}
