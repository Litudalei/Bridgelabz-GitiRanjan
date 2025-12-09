package com.doho.Day21;



import org.junit.Test;
import static org.junit.Assert.*;

public class MoodAnalyzerTest {

    @Test
    public void givenSadMessage_ShouldReturnSad() throws Exception {
        MoodAnalyser analyser = new MoodAnalyser("I am in Sad Mood");
        assertEquals("SAD", analyser.analyseMood());
    }

    @Test
    public void givenHappyMessage_ShouldReturnHappy() throws Exception {
        MoodAnalyser analyser = new MoodAnalyser("I am in Happy Mood");
        assertEquals("HAPPY", analyser.analyseMood());
    }

    @Test
    public void givenNullMessage_ShouldThrowEnteredNullException() {
        try {
            MoodAnalyser analyser = new MoodAnalyser(null);
            analyser.analyseMood();
            fail("Expected MoodAnalysisException");
        } catch (MoodException e) {
            assertEquals(MoodException.ExceptionType.ENTERED_NULL, e.type);
        }
    }

    @Test
    public void givenEmptyMessage_ShouldThrowEnteredEmptyException() {
        try {
            MoodAnalyser analyser = new MoodAnalyser("");
            analyser.analyseMood();
            fail("Expected MoodAnalysisException");
        } catch (MoodException e) {
            assertEquals(MoodException.ExceptionType.ENTERED_EMPTY, e.type);
        }
    }
}

