package io.github.PlastiktuetePNG.cli.input;
import io.github.PlastiktuetePNG.cli.input.Validators.Directory;
import io.github.PlastiktuetePNG.cli.input.Validators.Options;

import java.nio.file.*;

public class Parser {
    private final String[] args;
    private final Directory directory;
    private final Options options;

    public Parser(String[] args) {
        this.args = args;
        this.directory = new Directory(getArgs());
        this.options = new Options(getArgs());
    }

    public String[] getArgs() {
        return args;
    }
}
