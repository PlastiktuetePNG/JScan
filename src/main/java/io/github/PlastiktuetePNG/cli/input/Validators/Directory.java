package io.github.PlastiktuetePNG.cli.input.Validators;

import java.nio.file.*;

public class Directory {
    private final Path path;
    private final boolean hasSucceeded;

    public Directory(String[] args) {
        this.path = getPath(args);
        if (this.path == null) {
            this.hasSucceeded = false;
        }  else {
            this.hasSucceeded = true;
        }
    }

    private Path getPath(String[] args) {
        Path path = null;
        for (String arg : args) {
            if (Files.isDirectory(Paths.get(arg))) {
                path = Paths.get(arg);
                return path;
            }
        }
        return path;
    }
}
