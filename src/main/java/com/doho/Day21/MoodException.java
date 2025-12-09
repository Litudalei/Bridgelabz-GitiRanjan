package com.doho.Day21;


public class MoodException extends Exception {

    public enum ExceptionType {
        ENTERED_NULL,
        ENTERED_EMPTY
    }

    public ExceptionType type;

    public MoodException(ExceptionType type, String message) {
        super(message);
        this.type = type;
    }
}

