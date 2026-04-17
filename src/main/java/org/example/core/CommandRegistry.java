package org.example.core;

import org.example.command.Command;
import org.example.command.impl.*;

import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {

    public static Map<String, Command> getCommands(FileUtils fileUtils) {
        Map<String, Command> commands = new HashMap<>();
        commands.put("ls",new LsCommand(fileUtils));
        commands.put("cd", new CdCommand(fileUtils));
        commands.put("pwd", new PwdCommand(fileUtils));
        commands.put("touch", new TouchCommand(fileUtils));
        commands.put("rm", new RmCommand(fileUtils));
        commands.put("mkdir", new MkdirCommand(fileUtils));
        commands.put("mv", new MvCommand(fileUtils));
        commands.put("exit", new ExitCommand());
        commands.put("cp", new CpCommand(fileUtils));
        commands.put("cat", new CatCommand(fileUtils));
        commands.put("find", new FindCommand(fileUtils));
        commands.put("tail", new TailCommand(fileUtils));

        return commands;
    }
}
