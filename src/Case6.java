
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Case6 {

	 private static Map<String, AddressBook> addressBookMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Address Book System ---");
            System.out.println("1. Add New Address Book");
            System.out.println("2. Add Contact to Address Book");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. List All Address Books");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addNewAddressBook();
                    break;
                case 2:
                    addContactToAddressBook();
                    break;
                case 3:
                    editContactInAddressBook();
                    break;
                case 4:
                    deleteContactFromAddressBook();
                    break;
                case 5:
                    displayContactsOfAddressBook();
                    break;
                case 6:
                    listAllAddressBooks();
                    break;
                case 7:
                    System.out.println("Exiting program. Bye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addNewAddressBook() {
        System.out.print("Enter unique address book name: ");
        String name = sc.nextLine();

        if (addressBookMap.containsKey(name)) {
            System.out.println("Address Book already exists!");
            return;
        }

        addressBookMap.put(name, new AddressBook());
        System.out.println("Address Book '" + name + "' created.");
    }

    private static AddressBook getAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = sc.nextLine();

        if (!addressBookMap.containsKey(name)) {
            System.out.println("Address Book not found!");
            return null;
        }
        return addressBookMap.get(name);
    }

    private static void addContactToAddressBook() {
        AddressBook addressBook = getAddressBook();
        if (addressBook == null) return;

        System.out.print("First Name: ");
        String fn = sc.nextLine();
        System.out.print("Last Name: ");
        String ln = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Mobile No: ");
        String mob = sc.nextLine();
        System.out.print("Address: ");
        String addr = sc.nextLine();
        System.out.print("State: ");
        String state = sc.nextLine();
        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("ZIP: ");
        String zip = sc.nextLine();

        Contact contact = new Contact(fn, ln, email, mob, addr, state, city, zip);
        addressBook.addContact(contact);
    }

    private static void editContactInAddressBook() {
        AddressBook addressBook = getAddressBook();
        if (addressBook == null) return;

        System.out.print("Enter first name of contact to edit: ");
        String name = sc.nextLine();

        System.out.println("Enter updated details:");

        System.out.print("Last Name: ");
        String ln = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Mobile No: ");
        String mob = sc.nextLine();
        System.out.print("Address: ");
        String addr = sc.nextLine();
        System.out.print("State: ");
        String state = sc.nextLine();
        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("ZIP: ");
        String zip = sc.nextLine();

        Contact updated = new Contact(name, ln, email, mob, addr, state, city, zip);
        addressBook.editContact(name, updated);
    }

    private static void deleteContactFromAddressBook() {
        AddressBook addressBook = getAddressBook();
        if (addressBook == null) return;

        System.out.print("Enter first name of contact to delete: ");
        String name = sc.nextLine();

        addressBook.deleteContact(name);
    }

    private static void displayContactsOfAddressBook() {
        AddressBook addressBook = getAddressBook();
        if (addressBook == null) return;

        addressBook.displayContacts();
    }

    private static void listAllAddressBooks() {
        if (addressBookMap.isEmpty()) {
            System.out.println("No Address Books created yet.");
        } else {
            System.out.println("Address Books: " + addressBookMap.keySet());
        }
    
                     // Print

    }
    
}

