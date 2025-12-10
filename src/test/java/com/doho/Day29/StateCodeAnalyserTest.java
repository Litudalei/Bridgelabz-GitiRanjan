package com.doho.Day29;

import org.junit.Assert;
import org.junit.Test;
import java.util.List;

public class StateCodeAnalyserTest {

    private static final String CORRECT_FILE = "./IndiaStateCode.csv";
    private static final String WRONG_FILE = "./WrongStateCode.csv";
    private static final String WRONG_TYPE_FILE = "./IndiaStateCode.txt";
    private static final String WRONG_DELIMITER_FILE = "./IndiaStateCodeWrongDelimiter.csv";
    private static final String WRONG_HEADER_FILE = "./IndiaStateCodeWrongHeader.csv";

    // 1. Happy TC → Correct File, Records Match
    @Test
    public void givenStateCodeCSV_WhenCorrect_ShouldReturnCorrectCount() throws Exception {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        List<CSVStates> count = analyser.loadStateCodeData(CORRECT_FILE);
        Assert.assertEquals(37, count.size()); // Example count
    }

    // 2. Sad TC → Wrong File Path
    @Test
    public void givenStateCodeCSV_WhenWrongFile_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCodeData(WRONG_FILE);
        } catch (CensusAnalyserException e) {
            Assert.assertEquals(CensusAnalyserException.ExceptionType.FILE_NOT_FOUND, e.type);
        }
    }

    // 3. Sad TC → Wrong File Type
    @Test
    public void givenStateCodeCSV_WhenWrongType_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCodeData(WRONG_TYPE_FILE);
        } catch (CensusAnalyserException e) {
            Assert.assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_FILE_TYPE, e.type);
        }
    }

    // 4. Sad TC → Wrong Delimiter
    @Test
    public void givenStateCodeCSV_WhenDelimiterWrong_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCodeData(WRONG_DELIMITER_FILE);
        } catch (CensusAnalyserException e) {
            Assert.assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_DELIMITER, e.type);
        }
    }

    // 5. Sad TC → Wrong Header
    @Test
    public void givenStateCodeCSV_WhenHeaderWrong_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCodeData(WRONG_HEADER_FILE);
        } catch (CensusAnalyserException e) {
            Assert.assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_HEADER, e.type);
        }
    }
}

