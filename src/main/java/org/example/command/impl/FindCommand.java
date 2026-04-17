package org.example.command.impl;

import org.example.command.Command;
import org.example.core.FileUtils;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class FindCommand implements Command {
    private final FileUtils fileUtils;

    public FindCommand(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: find <path> -name <pattern>");
            return;
        }

        Path tempPath = Paths.get(args[0]);
        Path searchPath = tempPath.isAbsolute()
                ? tempPath
                : fileUtils.getCurrentDir().resolve(args[0]);

        if (!Files.exists(searchPath)) {
            System.out.println("find: no such directory: " + searchPath);
            return;
        }

        String pattern = null;
        boolean onlyFiles = false;
        boolean onlyDirs = false;

        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "-name" -> {
                    if (i + 1 < args.length) {
                        pattern = args[++i];
                    }else {
                        System.out.println("find: missing argument after -name");
                        return;
                    }
                }
                case "-type" -> {
                    if (i + 1 < args.length) {
                        String type = args[++i];
                        if (!type.equals("f") && !type.equals("d")) {
                            System.out.println("find: invalid type: " + type + " (use f or d)");
                            return;
                        }
                        onlyFiles = type.equals("f");
                        onlyDirs = type.equals("d");
                    } else {
                        System.out.println("find: missing argument after -type");
                        return;
                    }
                }
            }
        }

        final String finalPattern = pattern;
        final boolean finalOnlyFiles = onlyFiles;
        final boolean finalOnlyDirs = onlyDirs;

        try {
            Files.walkFileTree(searchPath, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(Path p, BasicFileAttributes attrs) {
                    if (!finalOnlyDirs) applyFiltersAndPrint(p, finalPattern, finalOnlyFiles, false);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFileFailed(Path p, IOException e) {
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult preVisitDirectory(Path p, BasicFileAttributes attrs) {
                    if (!finalOnlyFiles) applyFiltersAndPrint(p, finalPattern, false, finalOnlyDirs);
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            System.out.println("find: error: " + e.getMessage());
        }
    }

    private void applyFiltersAndPrint(Path p, String pattern, boolean onlyFiles, boolean onlyDirs) {
        if (pattern != null) {
            String fileName = p.getFileName().toString();
            String regex = pattern.replace(".", "\\.").replace("*", ".*");
            if (!fileName.matches(regex)) return;
        }
        System.out.println(p.toAbsolutePath());
    }
}