package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class TailCommand implements Command {
    private final FileUtils fileUtils;

    public TailCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: tail [-n <lines>] [-c <bytes>] [-q] [-v] <path>");
            return;
        }

        int n = 10;          // numarul de linii default
        int bytes = -1;      // numarul de bytes (-c)
        boolean quiet = false;   // -q suprima header-ul
        boolean verbose = false; // -v afiseaza mereu header-ul
        String pathArg = null;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-n" -> {
                    if (i + 1 < args.length) {
                        try {
                            n = Integer.parseInt(args[++i]);
                        } catch (NumberFormatException e) {
                            System.out.println("tail: invalid number: " + args[i]);
                            return;
                        }
                    } else {
                        System.out.println("tail: missing argument after -n");
                        return;
                    }
                }
                case "-c" -> {
                    if (i + 1 < args.length) {
                        try {
                            bytes = Integer.parseInt(args[++i]);
                        } catch (NumberFormatException e) {
                            System.out.println("tail: invalid number: " + args[i]);
                            return;
                        }
                    } else {
                        System.out.println("tail: missing argument after -c");
                        return;
                    }
                }
                case "-q" -> quiet = true;
                case "-v" -> verbose = true;
                default -> pathArg = args[i];
            }
        }

        if (pathArg == null) {
            System.out.println("tail: missing file path");
            return;
        }

        Path tempPath = Paths.get(pathArg);
        Path file = tempPath.isAbsolute()
                ? tempPath
                : fileUtils.getCurrentDir().resolve(tempPath);

        if (!Files.exists(file)) {
            System.out.println("tail: no such file: " + file);
            return;
        }

        if (Files.isDirectory(file)) {
            System.out.println("tail: is a directory: " + file);
            return;
        }

        if (verbose || !quiet) {
            System.out.println("==> " + file.getFileName() + " <==");
        }

        try {
            if (bytes > 0) {
                byte[] allBytes = Files.readAllBytes(file);
                int start = Math.max(0, allBytes.length - bytes);
                System.out.print(new String(allBytes, start, allBytes.length - start));
            } else {
                List<String> lines = Files.readAllLines(file);
                int start = Math.max(0, lines.size() - n);
                lines.subList(start, lines.size()).forEach(System.out::println);
            }
        } catch (IOException e) {
            System.out.println("tail: error reading file: " + e.getMessage());
        }
    }
}