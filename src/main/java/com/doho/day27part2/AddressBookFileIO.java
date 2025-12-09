package com.doho.day27part2;

import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

public class AddressBookFileIO {

    private String fileName;

    public AddressBookFileIO(String fileName) {
        this.fileName = fileName;
    }

    // Write Contacts to File
    public void writeData(List<Person> persons) {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName))) {
            for (Person p : persons) {
                writer.write(p.toString());
                writer.newLine();
            }
            System.out.println("Data written to file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read Contacts from File
    public List<Person> readData() {
        try {
            return Files.lines(Paths.get(fileName))
                        .map(Person::fromString)
                        .collect(Collectors.toList());

        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Count Entries
    public long countEntries() {
        try {
            return Files.lines(Paths.get(fileName)).count();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return 0;
    }
}

