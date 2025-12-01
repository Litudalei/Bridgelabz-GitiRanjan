
import java.util.ArrayList;
import java.util.List;

public class AddressBookCase8 {

    private List<Contact> contacts = new ArrayList<>();

    // 🔥 Add Contact with Duplicate Check using Streams
    public void addContact(Contact contact) {

        boolean isDuplicate = contacts.stream()
                .anyMatch(c -> c.equals(contact));

        if (isDuplicate) {
            System.out.println("❌ Duplicate Entry! Person already exists in Address Book.");
            return;
        }

        contacts.add(contact);
        System.out.println("✔ Contact added successfully!");
    }

    // Edit existing contact
    public boolean editContact(String firstName, Contact updated) {
        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {

                // Extra check: Do not allow editing to become a duplicate
                boolean conflict = contacts.stream()
                        .anyMatch(existing -> existing.equals(updated) && existing != c);

                if (conflict) {
                    System.out.println("❌ Edit failed! Updated details conflict with an existing user.");
                    return false;
                }

                c.setLastName(updated.getLastName());
                c.setEmail(updated.getEmail());
                c.setMobileNumber(updated.getMobileNumber());
                c.setAddress(updated.getAddress());
                c.setState(updated.getState());
                c.setCity(updated.getCity());
                c.setZip(updated.getZip());

                System.out.println("✔ Contact updated successfully!");
                return true;
            }
        }
        System.out.println("❌ Contact not found.");
        return false;
    }

    // Delete
    public boolean deleteContact(String firstName) {
        boolean removed = contacts.removeIf(c ->
                c.getFirstName().equalsIgnoreCase(firstName)
        );

        if (removed)
            System.out.println("✔ Contact deleted!");
        else
            System.out.println("❌ Contact not found!");

        return removed;
    }

    public void displayContacts() {
        if (contacts.isEmpty())
            System.out.println("Address Book is empty.");
        else
            contacts.forEach(System.out::println);
    }
}
