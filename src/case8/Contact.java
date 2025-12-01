package case8;



import java.util.Objects;

public class Contact {

    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String address;
    private String state;
    private String city;
    private String zip;

    public Contact(String firstName, String lastName, String email,
                   String mobileNumber, String address, String state,
                   String city, String zip) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.address = address;
        this.state = state;
        this.city = city;
        this.zip = zip;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getMobileNumber() { return mobileNumber; }
    public String getAddress() { return address; }
    public String getState() { return state; }
    public String getCity() { return city; }
    public String getZip() { return zip; }

    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public void setAddress(String address) { this.address = address; }
    public void setState(String state) { this.state = state; }
    public void setCity(String city) { this.city = city; }
    public void setZip(String zip) { this.zip = zip; }

    // Duplicate check based on first + last name
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return firstName.equalsIgnoreCase(contact.firstName) &&
               lastName.equalsIgnoreCase(contact.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName.toLowerCase(), lastName.toLowerCase());
    }

    @Override
    public String toString() {
        return "\nContact {" +
                "First Name='" + firstName + '\'' +
                ", Last Name='" + lastName + '\'' +
                ", Email='" + email + '\'' +
                ", Mobile='" + mobileNumber + '\'' +
                ", Address='" + address + '\'' +
                ", State='" + state + '\'' +
                ", City='" + city + '\'' +
                ", ZIP='" + zip + '\'' +
                '}';
    }
}

