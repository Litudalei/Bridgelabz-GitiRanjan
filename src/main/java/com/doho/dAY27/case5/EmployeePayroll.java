package com.doho.dAY27.case5;

public class EmployeePayroll {
    private int id;
    private String name;
    private double salary;

    public EmployeePayroll(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public EmployeePayroll(int id2, String name2, int salary2) {
		// TODO Auto-generated constructor stub
	}

	@Override
    public String toString() {
        return id + "," + name + "," + salary;
    }
}

