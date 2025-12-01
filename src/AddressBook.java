
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AddressBook {

    private List<Contact> contacts = new ArrayList<>();
    
   Scanner sc=new Scanner(System.in);
    // Add a single contact
    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact added successfully!");
    }

    // Add multiple contacts
    public void addMultipleContacts(List<Contact> contactList) {
        contacts.addAll(contactList);
        System.out.println("Multiple contacts added!");
    }

    // Edit a contact using first name
    public boolean editContact(String firstName, Contact updatedInfo) {
        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                contact.setLastName(updatedInfo.getLastName());
                contact.setEmail(updatedInfo.getEmail());
                contact.setMobileNumber(updatedInfo.getMobileNumber());
                contact.setAddress(updatedInfo.getAddress());
                contact.setState(updatedInfo.getState());
                contact.setCity(updatedInfo.getCity());
                contact.setZip(updatedInfo.getZip());
                System.out.println("Contact updated successfully!");
                return true;
            }
        }
        System.out.println("Contact not found!");
        return false;
    }

    // Delete a contact using first name
    public boolean deleteContact(String firstName) {
        return contacts.removeIf(contact -> 
            contact.getFirstName().equalsIgnoreCase(firstName)
        );
    }

    // Display all contacts
    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Address Book is empty.");
        } else {
            contacts.forEach(System.out::println);
        }}
        

    }

