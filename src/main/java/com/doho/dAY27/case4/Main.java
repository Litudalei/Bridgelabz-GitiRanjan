package com.doho.dAY27.case4;

import java.util.Arrays;
import java.util.List;

import com.doho.dAY27.case3.EmployeePayroll;

public class Main {
    public static void main(String[] args) {

        List<EmployeePayroll> employeeList = Arrays.asList(
                new EmployeePayroll(1, "John", 50000),
                new EmployeePayroll(2, "Emma", 60000),
                new EmployeePayroll(3, "Robert", 55000)
        );

        String filePath = "employee-payroll.txt";

        EmployeePayrollService service = new EmployeePayrollService();

        // Write Employee Payroll to file
        service.writeData(employeeList, filePath);

        // Print Payroll File Contents
        service.printData(filePath);

        // Count Entries in File
        long entryCount = service.countEntries(filePath);

        System.out.println("\nTotal entries found: " + entryCount);
    }
}
