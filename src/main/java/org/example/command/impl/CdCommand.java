package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CdCommand implements Command {

    private final FileUtils fileUtils;

    public CdCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0)
        {
            System.out.println("Usage: CdCommand <path>");
            return;
        }

        Path tempPath = Paths.get(args[0]);
        Path folder = tempPath.isAbsolute()
                ? tempPath
                : fileUtils.getCurrentDir().resolve(tempPath);

        if(!Files.exists(folder)) {
            System.out.println("cd:no such folder " + folder);
            return;
        }

        if(!Files.isDirectory(folder)) {
            System.out.println("cd:not a directory " + folder);
            return;
        }

        fileUtils.setCurrentDir(folder);
    }
}
