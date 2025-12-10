package com.doho.Day28;

import java.io.*;
import java.nio.file.*;
import java.util.*;


public class AddressBookIOService {

    private static final String CSV_FILE = "addressbook.csv";
    private static final String JSON_FILE = "addressbook.json";

    // -----------------------------
    // UC 14: Write to CSV
    // -----------------------------
    public static void writeToCSV(List<Person> list) {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(CSV_FILE))) {
            for (Person p : list) {
                writer.write(p.toString());
                writer.newLine();
            }
            System.out.println("CSV File Written Successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ------------------------------------
    // UC 15: Read from CSV
    // ------------------------------------
    public static List<Person> readFromCSV() {
        List<Person> list = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Person p = new Person(data[0], data[1], data[2], data[3],
                                      data[4], data[5], data[6]);
                list.add(p);
            }
            System.out.println("CSV File Read Successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ------------------------------------
    // UC 15: Write to JSON
    // ------------------------------------
    public static void writeToJSON(List<Person> list) {
        Gson gson = new Gson();
        String json = gson.toJson(list);

        try (FileWriter writer = new FileWriter(JSON_FILE)) {
            writer.write(json);
            System.out.println("JSON File Written Successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ------------------------------------
    // UC 15: Read from JSON
    // ------------------------------------
    public static List<Person> readFromJSON() {
        Gson gson = new Gson();
        List<Person> list = new ArrayList<>();

        try (FileReader reader = new FileReader(JSON_FILE)) {
            list = gson.fromJson(reader, new TypeToken<List<Person>>() {

				public Object getType() {
					// TODO Auto-generated method stub
					return null;
				}}.getType());
            System.out.println("JSON File Read Successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }
}

