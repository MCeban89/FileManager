package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class CpCommand implements Command {
    private final FileUtils fileUtils;

    public CpCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args)
    {
        if(args.length < 2){
            System.out.println("Usage: cp [-r] <source> <destination> ");
            return;
        }

        boolean recursive = false;
        String sourcePath;
        String  destinationPath;

        if(args[0].equals("-r")){
            recursive = true;
            if(args.length < 3){
                System.out.println("Usage: cp [-r] <source> <destination>");
                return;
            }
            sourcePath = args[1];
            destinationPath = args[2];
        }else{
            sourcePath = args[0];
            destinationPath = args[1];
        }

        Path tempSource = Paths.get(sourcePath);
        Path source = tempSource.isAbsolute()
                ? tempSource
                : fileUtils.getCurrentDir().resolve(sourcePath);

        Path tempDestination = Paths.get(destinationPath);
        Path destination = tempDestination.isAbsolute()
                ? tempDestination
                : fileUtils.getCurrentDir().resolve(destinationPath);


        if(!Files.exists(source)){
            System.out.println("Source does not exist");
            return;
        }

        if(Files.isDirectory(source) && !recursive) {
            System.out.println("cp use -r to copy directory");
            return;
        }

        if(Files.isDirectory(destination)){
            destination = destination.resolve(source.getFileName());
        }

        try {
            if(recursive && Files.isDirectory(source)){
                copyDirectory(source, destination);
            }else{
                Files.copy(source, destination);
            }
        }catch (IOException e){
            System.out.println("Error while moving source file " + e.getMessage());
        }

    }

    private void copyDirectory(Path source, Path destination) throws IOException {
        Files.createDirectories(destination);

        try (Stream<Path> paths = Files.walk(source)) {
            paths.forEach(src -> {
                Path dest = destination.resolve(source.relativize(src));
                try {
                    if (Files.isDirectory(src)) {
                        Files.createDirectories(dest);
                    } else {
                        Files.copy(src, dest);
                    }
                } catch (IOException e) {
                    System.out.println("cp: error copying " + src + ": " + e.getMessage());
                }
            });
        }
    }
}
