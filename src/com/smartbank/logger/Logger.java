package com.smartbank.logger;

import java.time.LocalDateTime;

public interface Logger {

    default void logInfo(String message) {
        System.out.println("[INFO " + LocalDateTime.now() + "] " + message);
    }

    static String format(String message) {
        return "[LOG] " + message;
    }
}
