package com.doho.dAY27.case6;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<EmployeePayroll> employees = Arrays.asList(
                new EmployeePayroll(1, "John", 50000),
                new EmployeePayroll(2, "Emma", 60000),
                new EmployeePayroll(3, "Robert", 55000)
        );

        String filePath = "employee-payroll.txt";

        EmployeePayrollService service = new EmployeePayrollService();

        // Write the payroll data to file
        service.writeData(employees, filePath);

        // Read payroll data back for analysis
        List<EmployeePayroll> readEmployees = service.readData(filePath);

        System.out.println("\n--- Employee Payroll Loaded from File ---");
        readEmployees.forEach(System.out::println);

        // Count entries
        System.out.println("\nEntries found: " + service.countEntries(filePath));
    }
}
