package com.doho.day27part2;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {
    private List<Person> persons = new ArrayList<>();

    public void addPerson(Person p) {
        persons.add(p);
    }

    public List<Person> getPersons() {
        return persons;
    }
}

