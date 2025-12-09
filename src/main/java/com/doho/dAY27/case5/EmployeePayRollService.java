package com.doho.dAY27.case5;

import java.io.*;
import java.util.List;

public class EmployeePayRollService {

    // Write employee payroll data to file
    public void writeData(List<EmployeePayroll> empList, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (EmployeePayroll emp : empList) {
                writer.write(emp.toString());
                writer.newLine();
            }

            System.out.println("Employee Payroll written to file.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Count number of entries (lines) in the file
    public long countEntries(String filePath) {
        long count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            while (reader.readLine() != null) {
                count++;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return count;
    }

    // Show number of entries in the payroll file
    public void showNumberOfEntries(String filePath) {
        long entries = countEntries(filePath);
        System.out.println("Total number of payroll entries: " + entries);
    }
}

