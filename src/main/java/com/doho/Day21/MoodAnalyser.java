package com.doho.Day21;



public class MoodAnalyser {

    private String message;

    public MoodAnalyser(String message) {
        this.message = message;
    }

    public String analyseMood() throws MoodException {

        if (message == null) {
            throw new MoodException(
                    MoodException.ExceptionType.ENTERED_NULL,
                    "Message cannot be null");
        }

        if (message.trim().isEmpty()) {
            throw new MoodException(
                    MoodException.ExceptionType.ENTERED_EMPTY,
                    "Message cannot be empty");
        }

        if (message.toLowerCase().contains("sad"))
            return "SAD";

        return "HAPPY";
    }
}

