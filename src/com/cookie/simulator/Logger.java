package com.cookie.simulator;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {
    private static Logger instance = new Logger();
    private PrintWriter writer;

    private Logger() {
        try {
            writer = new PrintWriter(new FileWriter("simulation.txt"));
        } catch (IOException e) {
            System.out.println("Error initializing logger: " + e.getMessage());
            System.exit(1);
        }
    }

    public static Logger getInstance() {
        return instance;
    }

    public void log(String message) {
        writer.println(message);
    }

    public void close() {
        writer.close();
    }
}
