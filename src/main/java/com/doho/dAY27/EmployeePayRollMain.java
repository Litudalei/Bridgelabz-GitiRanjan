package com.doho.dAY27;

public class EmployeePayRollMain {
    public static void main(String[] args) {

        EmployeePayRollService service = new EmployeePayRollService();

        // Read from console and add to list
        service.readEmployeeData();

        // Write list to file
        service.writeDataToFile();

        // Read from file and print to console
        service.readDataFromFile();
    }
}
