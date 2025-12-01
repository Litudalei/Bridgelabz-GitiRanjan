
import java.util.*;

public class Main {
    public static void main(String[] args) {

        AddressBook addressBook = new AddressBook();

        // Adding single contact
        Contact c1 = new Contact(
                "John", "Doe", "john@gmail.com", "9876543210",
                "Street 1", "California", "LA", "90001");
        addressBook.addContact(c1);

        // Adding multiple contacts
        Contact c2 = new Contact("Mark", "Smith", "mark@yahoo.com",
                "9988776655", "Street 2", "Texas", "Dallas", "75001");

        Contact c3 = new Contact("Sara", "Lee", "sara@gmail.com",
                "8855223366", "Street 3", "Florida", "Miami", "33010");

        List<Contact> contactList = Arrays.asList(c2, c3);
        addressBook.addMultipleContacts(contactList);

        // Display contacts
        System.out.println("\n--- All Contacts ---");
        addressBook.displayContacts();

        // Edit Contact (using first name)
        Contact updated = new Contact(
                "John", "Updated", "john_new@gmail.com", "1112223333",
                "New Address", "New State", "New City", "99999"
        );

        addressBook.editContact("John", updated);

        // Delete Contact
        boolean deleted = addressBook.deleteContact("Sara");
        if (deleted) System.out.println("Sara deleted!");

        // Display after update/delete
        System.out.println("\n--- Updated Contacts ---");
        addressBook.displayContacts();
    }
}

