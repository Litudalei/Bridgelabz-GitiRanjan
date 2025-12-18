package com.test.JdbcPayRollDay34;

import java.time.LocalDate;
import java.util.List;

public class EmployeePayRoll {
    public int id;
    public String name;
    public double salary;
    public LocalDate startDate;
    
    private List<String> departments;

	public EmployeePayRoll(int id, String name, double salary, LocalDate startDate, List<String> departments) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.startDate = startDate;
		this.departments = departments;
	}

	@Override
	public String toString() {
		return "EmployeePayRoll [id=" + id + ", name=" + name + ", salary=" + salary + ", startDate=" + startDate
				+ ", departments=" + departments + "]";
	}  
    

}