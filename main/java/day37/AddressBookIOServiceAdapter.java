package day37;



public interface AddressBookIOServiceAdapter {
    void writeData(AddressBook addressBook);
    void readData(AddressBook addressBook);
    long countEntries();
}
