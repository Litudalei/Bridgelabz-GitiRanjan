package case8;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {

    private List<Contact> contacts = new ArrayList<>();

    public List<Contact> getContacts() {
        return contacts;
    }

    // Add Contact with duplicate check using Streams
    public void addContact(Contact contact) {
        boolean isDuplicate = contacts.stream()
                .anyMatch(c -> c.equals(contact));

        if (isDuplicate) {
            System.out.println("❌ Duplicate Entry! Person already exists.");
            return;
        }
        contacts.add(contact);
        System.out.println("✔ Contact Added Successfully!");
    }

    public boolean editContact(String firstName, Contact updated) {
        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {

                boolean conflict = contacts.stream()
                        .anyMatch(existing -> existing.equals(updated) && existing != c);

                if (conflict) {
                    System.out.println("❌ Updated contact duplicates another existing entry.");
                    return false;
                }

                c.setLastName(updated.getLastName());
                c.setEmail(updated.getEmail());
                c.setMobileNumber(updated.getMobileNumber());
                c.setAddress(updated.getAddress());
                c.setCity(updated.getCity());
                c.setState(updated.getState());
                c.setZip(updated.getZip());
                System.out.println("✔ Contact Updated Successfully!");
                return true;
            }
        }
        System.out.println("❌ Contact Not Found!");
        return false;
    }

    // Delete by name
    public boolean deleteContact(String firstName) {
        boolean removed = contacts.removeIf(c ->
                c.getFirstName().equalsIgnoreCase(firstName)
        );

        if (removed)
            System.out.println("✔ Contact Deleted!");
        else
            System.out.println("❌ Contact Not Found!");

        return removed;
    }

    // Display all contacts
    public void displayContacts() {
        if (contacts.isEmpty())
            System.out.println("No Contacts Available.");
        else
            contacts.forEach(System.out::println);
    }
}

