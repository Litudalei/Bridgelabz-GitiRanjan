package com.doho.Day28;

public class Person {
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phone;

    public Person(String firstName, String lastName, String address,
                  String city, String state, String zip, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return firstName + "," + lastName + "," + address + "," +
               city + "," + state + "," + zip + "," + phone;
    }
}
