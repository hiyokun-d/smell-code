package theBloaters.before;

/**
 * Class CustomerInfo ini bagian dari hasil refactor introduce Parameter Object untuk
 * menggantikan parameter yang tadi kebanyakan di orderProcessor
 */
public class CustomerInfo {
    private String name;
    private String email;
    private String phone;

    public CustomerInfo(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName()  { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
