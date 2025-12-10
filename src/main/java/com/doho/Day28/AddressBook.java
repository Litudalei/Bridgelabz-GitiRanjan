package com.doho.Day28;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {

    private List<Person> personList;

    public AddressBook() {
        this.personList = new ArrayList<>();
    }

    public void addPerson(Person person) {
        personList.add(person);
    }

    public List<Person> getPersonList() {
        return personList;
    }
}

