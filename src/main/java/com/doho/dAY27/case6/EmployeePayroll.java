package com.doho.dAY27.case6;

public class EmployeePayroll {
    private int id;
    private String name;
    private double salary;

    public EmployeePayroll(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Convert CSV String (id,name,salary) to Employee object
    public static EmployeePayroll fromString(String line) {
        String[] data = line.split(",");
        return new EmployeePayroll(
                Integer.parseInt(data[0].trim()),
                data[1].trim(),
                Double.parseDouble(data[2].trim())
        );
    }

    @Override
    public String toString() {
        return id + "," + name + "," + salary;
    }
}

