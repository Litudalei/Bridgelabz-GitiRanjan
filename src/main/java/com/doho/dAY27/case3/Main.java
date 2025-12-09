package com.doho.dAY27.case3;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Test Employee Payroll Data
        List<EmployeePayroll> employeeList = Arrays.asList(
                new EmployeePayroll(1, "John", 50000),
                new EmployeePayroll(2, "Emma", 60000),
                new EmployeePayroll(3, "Robert", 55000)
        );

        String filePath = "employee-payroll.txt";

        EmployeePayRollService service = new EmployeePayRollService();

        // Write Employee Payroll to File
        service.writeData(employeeList, filePath);

        // Count Entries in File
        long entries = service.countEntries(filePath);

        System.out.println("Number of entries in payroll file: " + entries);
    }
}

