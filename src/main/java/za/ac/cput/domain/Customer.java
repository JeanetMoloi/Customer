package za.ac.cput.domain;

public class Customer {
    private String customerID;
    private String firstName;
    private String lastName;
    private String emailAddress;

    public Customer(Builder builder) {
        this.customerID = customerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;

    }
    @Override
    public String toString() {
        return "Customer{"
                + "customerID='" + customerID + '\''+
                ", firstName='" + firstName + '\''+
                ", lastName='" + lastName + '\''+
                ", emailAddress='" + emailAddress + '\''+
                '}';
    }
}
