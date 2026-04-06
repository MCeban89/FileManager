package org.example.core;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUtils {
    private Path currentDir;

    public FileUtils(String path) {
        this.currentDir = Paths.get(path) ;
    }

    public Path getCurrentDir() {
        return currentDir;
    }

    public void setCurrentDir(Path currentDir) {
        this.currentDir = currentDir;
    }
}
