package org.example.command.imp;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.nio.file.Path;
import java.nio.file.Paths;

public class CdCommand implements Command {

    private FileUtils fileUtils;

    public CdCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    public void execute(String[] args) {

        Path folder = Paths.get(args[0]);

        fileUtils.setCurrentDir(folder);
    }
}
