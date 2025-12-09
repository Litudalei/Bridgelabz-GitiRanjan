package com.doho.dAY27;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeePayRollService {

    private List<EmployeePayRoll> employeeList = new ArrayList<>();
    private static final String FILE_PATH = "employee-payroll.txt";

    // Read employee details from console
    public void readEmployeeData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        employeeList.add(new EmployeePayRoll(id, name, salary));
    }

    // Write employee data to file
    public void writeDataToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (EmployeePayRoll emp : employeeList) {
                writer.write(emp.toString());
                writer.newLine();
            }
            System.out.println("\nData successfully written to file: " + FILE_PATH);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read employee data from file
    public void readDataFromFile() {
        System.out.println("\n--- Reading from File ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                EmployeePayRoll emp = new EmployeePayRoll(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2])
                );
                System.out.println(emp.toPrettyString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

