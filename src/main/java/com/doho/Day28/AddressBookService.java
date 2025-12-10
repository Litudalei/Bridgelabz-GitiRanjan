package com.doho.Day28;

import java.util.List;

public class AddressBookService {

    private AddressBook addressBook;

    public AddressBookService() {
        this.addressBook = new AddressBook();
    }

    public void addPerson(Person person) {
        addressBook.addPerson(person);
    }

    public void writeCSV() {
        AddressBookIOService.writeToCSV(addressBook.getPersonList());
    }

    public void writeJSON() {
        AddressBookIOService.writeToJSON(addressBook.getPersonList());
    }

    public List<Person> readCSV() {
        return AddressBookIOService.readFromCSV();
    }

    public List<Person> readJSON() {
        return AddressBookIOService.readFromJSON();
    }
}
