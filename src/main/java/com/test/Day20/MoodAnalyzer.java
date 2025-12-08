package com.test.Day20;



public class MoodAnalyzer {

    public String analyseMood(String message) throws MoodAnalysisException {

        if (message == null)
            throw new MoodAnalysisException("Message cannot be null");
        if (message.trim().isEmpty())
            throw new MoodAnalysisException("Message cannot be empty");

        String msg = message.toLowerCase();
        if (msg.contains("sad"))
            return "SAD";
        else
            return "HAPPY";
    }
}
