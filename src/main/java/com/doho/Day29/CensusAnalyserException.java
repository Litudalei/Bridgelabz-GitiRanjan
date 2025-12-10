package com.doho.Day29;

public class CensusAnalyserException extends Exception {

    public enum ExceptionType {
        FILE_NOT_FOUND,
        INCORRECT_FILE_TYPE,
        INCORRECT_DELIMITER,
        INCORRECT_HEADER,
        INVALID_DATA
    }

    public ExceptionType type;

    public CensusAnalyserException(String message, ExceptionType type) {
        super(message);
        this.type = type;
    }
}
