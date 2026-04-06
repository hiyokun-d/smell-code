package theCouplers.before;

public class Customer {
    private String  name;
    private String  email;
    private Address address;

    public Customer(String name, String email, Address address) {
        this.name    = name;
        this.email   = email;
        this.address = address;
    }

    public String getName()  { return name; }
    public String getEmail() { return email; }
    public String getCity()  { return address.getCity(); }
}
