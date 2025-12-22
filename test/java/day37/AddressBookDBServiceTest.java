package day37;




import org.junit.jupiter.api.Test;

import day37.AddressBookDBService;
import day37.ContactPerson;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AddressBookDBServiceTest {

    @Test
    public void givenDB_WhenReadAllContacts_ShouldReturnList() throws Exception {
        AddressBookDBService service = new AddressBookDBService();
        List<ContactPerson> contacts = service.readAllContacts();
        assertNotNull(contacts);
        // optional: assertTrue(contacts.size() >= 0);
    }
}
