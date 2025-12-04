
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AddressBook {
    private List<Contact> contacts = new ArrayList<>();

    // Add new contact
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // Edit existing contact by first name
    public boolean editContact(String firstName, Contact updatedInfo) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getFirstName().equalsIgnoreCase(firstName)) {
                contacts.set(i, updatedInfo);
                return true;
            }
        }
        return false;
    }

    // Delete contact by first name
    public boolean deleteContact(String firstName) {
        return contacts.removeIf(c -> c.getFirstName().equalsIgnoreCase(firstName));
    }

    // Search by City
    public List<Contact> searchByCity(String city) {
        return contacts.stream()
                .filter(c -> c.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

    // Search by State
    public List<Contact> searchByState(String state) {
        return contacts.stream()
                .filter(c -> c.getState().equalsIgnoreCase(state))
                .collect(Collectors.toList());
    }

    // View Persons by City (Dictionary using Map)
    public Map<String, List<Contact>> viewByCity() {
        return contacts.stream()
                .collect(Collectors.groupingBy(Contact::getCity));
    }

    // View Persons by State
    public Map<String, List<Contact>> viewByState() {
        return contacts.stream()
                .collect(Collectors.groupingBy(Contact::getState));
    }

    // Count by City
    public long countByCity(String city) {
        return contacts.stream()
                .filter(c -> c.getCity().equalsIgnoreCase(city))
                .count();
    }

    // Count by State
    public long countByState(String state) {
        return contacts.stream()
                .filter(c -> c.getState().equalsIgnoreCase(state))
                .count();
    }

    // Display all contacts
    public void displayContacts() {
        contacts.forEach(System.out::println);
    }
 // Sort by City
 // Sort by City
    public List<Contact> sortByCity() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getCity))
                .collect(Collectors.toList());
    }

    // Sort by State
    public List<Contact> sortByState() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getState))
                .collect(Collectors.toList());
    }

    // Sort by Zip
    public List<Contact> sortByZip() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getZip))
                .collect(Collectors.toList());
    }



}

