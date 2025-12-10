package com.doho.Day29;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StateCensusAnalyserTest {

    private static final String CORRECT_FILE = "./IndiaStateCensusData.csv";
    private static final String WRONG_FILE = "./WrongPath.csv";
    private static final String WRONG_TYPE_FILE = "./IndiaStateCensusData.txt";
    private static final String WRONG_DELIMITER_FILE = "./IndiaStateCensusWrongDelimiter.csv";
    private static final String WRONG_HEADER_FILE = "./IndiaStateCensusWrongHeader.csv";

    // 1. Happy Test Case — Record Count Matches
    @Test
    public void givenCensusCSVFile_WhenCorrect_ShouldReturnCorrectRecords() throws Exception {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        List<CSVStateCensus> count = analyser.loadStateCensusData(CORRECT_FILE);
        Assertions.assertEquals(29, count.size());  // Example expected count
    }

    // 2. Sad Test Case — Incorrect File Name
    @Test
    public void givenCensusCSVFile_WhenPathIncorrect_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCensusData(WRONG_FILE);
        } catch (CensusAnalyserException e) {
            Assertions.assertEquals(CensusAnalyserException.ExceptionType.FILE_NOT_FOUND, e.type);
        }
    }

    // 3. Sad Test Case — Incorrect File Type
    @Test
    public void givenCensusCSVFile_WhenTypeIncorrect_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCensusData(WRONG_TYPE_FILE);
        } catch (CensusAnalyserException e) {
            Assertions.assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_FILE_TYPE, e.type);
        }
    }

    // 4. Sad Test Case — Incorrect Delimiter
    @Test
    public void givenCensusCSVFile_WhenDelimiterIncorrect_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCensusData(WRONG_DELIMITER_FILE);
        } catch (CensusAnalyserException e) {
            Assertions.assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_DELIMITER, e.type);
        }
    }

    // 5. Sad Test Case — Incorrect Header
    @Test
    public void givenCensusCSVFile_WhenHeaderIncorrect_ShouldThrowException() {
        StateCensusAnalyser analyser = new StateCensusAnalyser();
        try {
            analyser.loadStateCensusData(WRONG_HEADER_FILE);
        } catch (CensusAnalyserException e) {
            Assertions.assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_HEADER, e.type);
        }
    }
}
