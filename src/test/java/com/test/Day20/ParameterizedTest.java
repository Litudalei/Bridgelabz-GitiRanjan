package com.test.Day20;




import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ParameterizedTest {

    @org.junit.jupiter.params.ParameterizedTest
    @ValueSource(strings = {
            "I am in Happy Mood",
            "Feeling very HAPPY today",
            "What a happy moment"
    })
    void multipleHappyMessages_shouldReturnHappy(String input) throws Exception {
        MoodAnalyzer analyser = new MoodAnalyzer();
        assertEquals("HAPPY", analyser.analyseMood(input));
    }

    @org.junit.jupiter.params.ParameterizedTest
    @ValueSource(strings = {
            "I am in Sad Mood",
            "This is a sad moment",
            "Feeling SAD today"
    })
    void multipleSadMessages_shouldReturnSad(String input) throws Exception {
        MoodAnalyzer analyser = new MoodAnalyzer();
        assertEquals("SAD", analyser.analyseMood(input));
    }
}

