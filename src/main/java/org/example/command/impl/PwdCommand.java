package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

public class PwdCommand implements Command {
    private final FileUtils fileUtils;

    public PwdCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        System.out.println(fileUtils.getCurrentDir());
    }
}
