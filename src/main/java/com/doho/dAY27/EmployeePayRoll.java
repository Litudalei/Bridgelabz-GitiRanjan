package com.doho.dAY27;

public class EmployeePayRoll {
    private int id;
    private String name;
    private double salary;

    public EmployeePayRoll(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return id + "," + name + "," + salary;
    }

    // For printing readable format
    public String toPrettyString() {
        return "Employee { id=" + id + ", name='" + name + "', salary=" + salary + " }";
    }
}
