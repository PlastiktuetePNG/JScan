package io.github.PlastiktuetePNG;

import io.github.PlastiktuetePNG.cli.input.Parser;

public class Main {
    public static void main(String[] args) {
        //args set to constant value only for debugging purposes; TODO remove later
        args = new String[]{"local", "/home/leon/Downloads", "--option"};
        Parser parser = new Parser(args);
    }
}