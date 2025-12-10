package com.doho.Day28;

public class Main {

    public static void main(String[] args) {

        AddressBookService service = new AddressBookService();

        // Add some demo records
        service.addPerson(new Person("Arjun", "Das", "Street 1", "Hyd",
                                     "TS", "500001", "9999999999"));

        service.addPerson(new Person("Ravi", "Kumar", "Street 2", "Hyd",
                                     "TS", "500002", "8888888888"));

        // UC 14: Save to CSV
        service.writeCSV();

        // UC 15: Save to JSON
        service.writeJSON();

        System.out.println("\nReading from CSV:");
        service.readCSV().forEach(System.out::println);

        System.out.println("\nReading from JSON:");
        service.readJSON().forEach(System.out::println);
    }
}
