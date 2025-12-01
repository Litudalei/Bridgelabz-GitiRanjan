package case8;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AddressBookSystemMain {

    private static Map<String, AddressBook> addressBookMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Address Book System =====");
            System.out.println("1. Create New Address Book");
            System.out.println("2. Add Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. List All Address Books");
            System.out.println("7. Search Person by City");
            System.out.println("8. Search Person by State");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : addNewAddressBook();
                case 2 : addContactToAddressBook();
                case 3 : editContactInAddressBook();
                case 4 : deleteContactFromAddressBook();
                case 5 : displayContactsOfAddressBook();
                case 6 : listAllAddressBooks();
                case 7  : searchByCity();
                case 8 : searchByState();
                case 9 : {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                case 10 : viewPersonsByCity();
                case 11 : viewPersonsByState();
                case 12 : countByCity();
                case 13  :countByState();

                default : System.out.println("Invalid choice!");
            }
        }
    }

    private static void addNewAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = sc.nextLine();

        if (addressBookMap.containsKey(name)) {
            System.out.println("Address Book Already Exists!");
            return;
        }

        addressBookMap.put(name, new AddressBook());
        System.out.println("✔ New Address Book Created: " + name);
    }

    private static AddressBook getAddressBook() {
        System.out.print("Enter Address Book Name: ");
        String name = sc.nextLine();

        if (!addressBookMap.containsKey(name)) {
            System.out.println("❌ Address Book Not Found!");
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
        System.out.print("Mobile: ");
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

        System.out.print("Enter First Name of person to edit: ");
        String name = sc.nextLine();

        System.out.println("Enter Updated Details:");
        System.out.print("Last Name: ");
        String ln = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Mobile: ");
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

        System.out.print("Enter First Name to delete: ");
        String name = sc.nextLine();

        addressBook.deleteContact(name);
    }

    private static void displayContactsOfAddressBook() {
        AddressBook addressBook = getAddressBook();
        if (addressBook == null) return;

        addressBook.displayContacts();
    }

    private static void listAllAddressBooks() {
        System.out.println("Address Books: " + addressBookMap.keySet());
    }

    // =====================================
    //      UC-8 : SEARCH PERSON (STREAMS)
    // =====================================

    private static void searchByCity() {
        System.out.print("Enter City Name: ");
        String city = sc.nextLine();

        System.out.println("\n--- Persons in City: " + city + " ---");

        addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(c -> c.getCity().equalsIgnoreCase(city))
                .forEach(System.out::println);
    }

    private static void searchByState() {
        System.out.print("Enter State Name: ");
        String state = sc.nextLine();

        System.out.println("\n--- Persons in State: " + state + " ---");

        addressBookMap.values().stream()
                .flatMap(book -> book.getContacts().stream())
                .filter(c -> c.getState().equalsIgnoreCase(state))
                .forEach(System.out::println);
    }
    private static void viewPersonsByCity() {

        System.out.print("Enter City Name: ");
        String city = sc.nextLine();

        // Stream across ALL address books & contacts
        Map<String, List<Contact>> cityPersonMap =
                addressBookMap.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(c -> c.getCity().equalsIgnoreCase(city))
                        .collect(java.util.stream.Collectors.groupingBy(Contact::getCity));

        if (cityPersonMap.isEmpty()) {
            System.out.println("No persons found in city: " + city);
            return;
        }

        System.out.println("\n--- Persons in City: " + city + " ---");
        cityPersonMap.forEach((ct, persons) -> persons.forEach(System.out::println));
    }
    private static void viewPersonsByState() {

        System.out.print("Enter State Name: ");
        String state = sc.nextLine();

        Map<String, List<Contact>> statePersonMap =
                addressBookMap.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(c -> c.getState().equalsIgnoreCase(state))
                        .collect(java.util.stream.Collectors.groupingBy(Contact::getState));

        if (statePersonMap.isEmpty()) {
            System.out.println("No persons found in state: " + state);
            return;
        }

        System.out.println("\n--- Persons in State: " + state + " ---");
        statePersonMap.forEach((st, persons) -> persons.forEach(System.out::println));
    }
    private static void countByCity() {

        System.out.print("Enter City Name: ");
        String city = sc.nextLine();

        long count =
                addressBookMap.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(c -> c.getCity().equalsIgnoreCase(city))
                        .count();

        System.out.println("\nTotal Persons in City '" + city + "' = " + count);
    }
    private static void countByState() {

        System.out.print("Enter State Name: ");
        String state = sc.nextLine();

        long count =
                addressBookMap.values().stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(c -> c.getState().equalsIgnoreCase(state))
                        .count();

        System.out.println("\nTotal Persons in State '" + state + "' = " + count);
    }


}
