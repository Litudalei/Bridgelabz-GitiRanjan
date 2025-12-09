package com.doho.day27part2;

import java.util.List;

public class AddressBookMain {
    public static void main(String[] args) {

        AddressBook book = new AddressBook();
        book.addPerson(new Person("John", "Doe", "Mumbai", "MH", "9876543210"));
        book.addPerson(new Person("Alice", "Roy", "Chennai", "TN", "9123456780"));

        AddressBookFileIO fileIO = new AddressBookFileIO("addressbook.txt");

        // WRITE TO FILE
        fileIO.writeData(book.getPersons());

        // COUNT ENTRIES
        long count = fileIO.countEntries();
        System.out.println("Total Entries : " + count);

        // READ FROM FILE
        List<Person> persons = fileIO.readData();
        System.out.println("\nContacts Read From File:");
        persons.forEach(System.out::println);
    }
}

