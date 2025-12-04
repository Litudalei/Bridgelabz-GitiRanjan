
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        while (true) {
            System.out.println("\n------ Address Book Menu ------");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search By City");
            System.out.println("5. Search By State");
            System.out.println("6. View Persons by City");
            System.out.println("7. View Persons by State");
            System.out.println("8. Count by City");
            System.out.println("9. Count by State");
            System.out.println("10. Display All Contacts");
            System.out.println("11. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 :{
                    System.out.print("First Name: "); String f = sc.nextLine();
                    System.out.print("Last Name: "); String l = sc.nextLine();
                    System.out.print("Address: "); String a = sc.nextLine();
                    System.out.print("City: "); String c = sc.nextLine();
                    System.out.print("State: "); String s = sc.nextLine();
                    System.out.print("ZIP: "); String z = sc.nextLine();
                    System.out.print("Phone: "); String p = sc.nextLine();
                    System.out.print("Email: "); String e = sc.nextLine();

                    addressBook.addContact(new Contact(f, l, a, c, s, z, p, e));
                }

                case 2 : {
                    System.out.print("Enter First Name to edit: ");
                    String name = sc.nextLine();

                    System.out.println("Enter New Details:");
                    System.out.print("First Name: "); String f = sc.nextLine();
                    System.out.print("Last Name: "); String l = sc.nextLine();
                    System.out.print("Address: "); String a = sc.nextLine();
                    System.out.print("City: "); String c = sc.nextLine();
                    System.out.print("State: "); String s = sc.nextLine();
                    System.out.print("ZIP: "); String z = sc.nextLine();
                    System.out.print("Phone: "); String p = sc.nextLine();
                    System.out.print("Email: "); String e = sc.nextLine();
                    System.out.println("12. Sort by City");
                    System.out.println("13. Sort by State");
                    System.out.println("14. Sort by Zip");


                    boolean updated = addressBook.editContact(name, new Contact(f, l, a, c, s, z, p, e));
                    System.out.println(updated ? "Contact Updated." : "Contact Not Found.");
                }

                case 3 : {
                    System.out.print("Enter First Name to delete: ");
                    String name = sc.nextLine();
                    boolean deleted = addressBook.deleteContact(name);
                    System.out.println(deleted ? "Deleted Successfully." : "Contact Not Found.");
                }

                case 4 : {
                    System.out.print("Enter City: ");
                    addressBook.searchByCity(sc.nextLine())
                            .forEach(System.out::println);
                }

                case 5 : {
                    System.out.print("Enter State: ");
                    addressBook.searchByState(sc.nextLine())
                            .forEach(System.out::println);
                }

                case 6 : System.out.println(addressBook.viewByCity());

                case 7 : System.out.println(addressBook.viewByState());

                case 8 : {
                    System.out.print("Enter City: ");
                    System.out.println("Count: " + addressBook.countByCity(sc.nextLine()));
                }

                case 9 : {
                    System.out.print("Enter State: ");
                    System.out.println("Count: " + addressBook.countByState(sc.nextLine()));
                }

                case 10 : addressBook.displayContacts();

                case 11 : {
                    System.out.println("Exiting...");
                    return;
                }
                case 12 : {
                    System.out.println("\n--- Sorted by City ---");
                    addressBook.sortByCity().forEach(System.out::println);
                }

                case 13 : {
                    System.out.println("\n--- Sorted by State ---");
                    addressBook.sortByState().forEach(System.out::println);
                }

                case 14 : {
                    System.out.println("\n--- Sorted by Zip ---");
                    addressBook.sortByZip().forEach(System.out::println);
                }


                default : System.out.println("Invalid Choice!");
            }
        }
    }
}

