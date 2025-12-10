package com.doho.Day29;

import java.io.*;
import java.util.*;

public class StateCensusAnalyser {

    private static final String EXPECTED_HEADER = "State,Population,AreaInSqKm,DensityPerSqKm";

    public List<CSVStateCensus> loadStateCensusData(String csvFilePath)
            throws CensusAnalyserException {

        if (!csvFilePath.endsWith(".csv")) {
            throw new CensusAnalyserException(
                    "Incorrect file type",
                    CensusAnalyserException.ExceptionType.INCORRECT_FILE_TYPE);
        }

        File file = new File(csvFilePath);
        if (!file.exists()) {
            throw new CensusAnalyserException(
                    "File not found",
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }

        List<CSVStateCensus> censusList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String header = reader.readLine();
            if (!header.equals(EXPECTED_HEADER)) {
                throw new CensusAnalyserException(
                        "CSV Header incorrect",
                        CensusAnalyserException.ExceptionType.INCORRECT_HEADER);
            }

            String line;
            while ((line = reader.readLine()) != null) {

                if (!line.contains(",")) {
                    throw new CensusAnalyserException(
                            "Incorrect delimiter",
                            CensusAnalyserException.ExceptionType.INCORRECT_DELIMITER);
                }

                String[] data = line.split(",");
                if (data.length < 4)
                    throw new CensusAnalyserException(
                            "Invalid Data",
                            CensusAnalyserException.ExceptionType.INVALID_DATA
                    );

                CSVStateCensus census = new CSVStateCensus(
                        data[0].trim(),
                        Integer.parseInt(data[1].trim()),
                        Integer.parseInt(data[2].trim()),
                        Integer.parseInt(data[3].trim())
                );

                censusList.add(census);
            }
        } catch (IOException e) {
            throw new CensusAnalyserException(
                    "IO Error: " + e.getMessage(),
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }

        return censusList;
    }
    public List<CSVStates> loadStateCodeData(String csvFilePath)
            throws CensusAnalyserException {

        if (!csvFilePath.endsWith(".csv")) {
            throw new CensusAnalyserException(
                    "Incorrect file type",
                    CensusAnalyserException.ExceptionType.INCORRECT_FILE_TYPE);
        }

        File file = new File(csvFilePath);
        if (!file.exists()) {
            throw new CensusAnalyserException(
                    "File not found",
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }

        List<CSVStates> stateCodeList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String header = reader.readLine();
            final String EXPECTED_HEADER = "SrNo,State Name,TIN,StateCode";

            if (!header.equals(EXPECTED_HEADER)) {
                throw new CensusAnalyserException(
                        "CSV Header incorrect",
                        CensusAnalyserException.ExceptionType.INCORRECT_HEADER);
            }

            Iterator<String> iterator = reader.lines().iterator();

            while (iterator.hasNext()) {
                String line = iterator.next();

                if (!line.contains(",")) {
                    throw new CensusAnalyserException(
                            "Incorrect delimiter",
                            CensusAnalyserException.ExceptionType.INCORRECT_DELIMITER);
                }

                String[] data = line.split(",");
                if (data.length < 4) {
                    throw new CensusAnalyserException(
                            "Invalid Data",
                            CensusAnalyserException.ExceptionType.INVALID_DATA);
                }

                CSVStates state = new CSVStates(
                        Integer.parseInt(data[0].trim()),
                        data[1].trim(),
                        Integer.parseInt(data[2].trim()),
                        data[3].trim()
                );

                stateCodeList.add(state);
            }

        } catch (IOException e) {
            throw new CensusAnalyserException(
                    "IO Error",
                    CensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }

        return stateCodeList;
    }

    
}



