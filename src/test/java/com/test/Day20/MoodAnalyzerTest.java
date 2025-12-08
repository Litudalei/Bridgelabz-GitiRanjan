package com.test.Day20;



import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoodAnalyzerTest {

    @Test
    void givenHappyMessage_shouldReturnHappy() throws Exception {
        MoodAnalyzer analyser = new MoodAnalyzer();
        assertEquals("HAPPY", analyser.analyseMood("I am in Happy Mood"));
    }

    @Test
    void givenSadMessage_shouldReturnSad() throws Exception {
        MoodAnalyzer analyser = new MoodAnalyzer();
        assertEquals("SAD", analyser.analyseMood("I am in Sad Mood"));
    }

    @Test
    void givenNullMessage_shouldThrowException() {
        MoodAnalyzer analyser = new MoodAnalyzer();
        Exception ex = assertThrows(MoodAnalysisException.class,
                () -> analyser.analyseMood(null));
        assertEquals("Message cannot be null", ex.getMessage());
    }

    @Test
    void givenEmptyMessage_shouldThrowException() {
        MoodAnalyzer analyser = new MoodAnalyzer();
        Exception ex = assertThrows(MoodAnalysisException.class,
                () -> analyser.analyseMood(""));
        assertEquals("Message cannot be empty", ex.getMessage());
    }
}

