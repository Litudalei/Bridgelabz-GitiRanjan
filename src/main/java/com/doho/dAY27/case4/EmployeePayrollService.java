package com.doho.dAY27.case4;

import java.io.*;
import java.util.List;

import com.doho.dAY27.EmployeePayRoll;
import com.doho.dAY27.case3.EmployeePayroll;

public class EmployeePayrollService {

    // Write employee payroll data to file
    public void writeData(List<EmployeePayroll> employeeList, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (EmployeePayroll emp : employeeList) {
                writer.write(emp.toString());
                writer.newLine();
            }

            System.out.println("Employee Payroll written to file successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Print payroll data from the file
    public void printData(String filePath) {
        System.out.println("\n--- Employee Payroll Data ---");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);  // print each employee entry
            }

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
}

