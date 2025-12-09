package com.doho.dAY27.case5;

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

        EmployeePayRollService service = new EmployeePayRollService();

        // Write employees to file
        service.writeData(employees, filePath);

        // Show number of entries using File I/O
        service.showNumberOfEntries(filePath);
    }
}

