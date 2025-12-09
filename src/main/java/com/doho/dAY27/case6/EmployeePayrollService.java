package com.doho.dAY27.case6;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeePayrollService {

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

    // Read employee payroll file into objects
    public List<EmployeePayroll> readData(String filePath) {
        List<EmployeePayroll> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                employees.add(EmployeePayroll.fromString(line));  // Convert text to object
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return employees;
    }

    // Count number of entries in the file
    public long countEntries(String filePath) {
        long count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            while (reader.readLine() != null) count++;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return count;
    }
}
