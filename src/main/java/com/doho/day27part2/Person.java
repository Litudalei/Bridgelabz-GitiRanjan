package com.doho.day27part2;

public class Person {
    private String firstName;
    private String lastName;
    private String city;
    private String state;
    private String phone;

    public Person(String firstName, String lastName, String city, String state, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
        this.state = state;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return firstName + "," + lastName + "," + city + "," + state + "," + phone;
    }

    public static Person fromString(String line) {
        String[] data = line.split(",");
        return new Person(data[0], data[1], data[2], data[3], data[4]);
    }
}

