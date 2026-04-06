package theBloaters.before;

/**
 * Class ShippingInfo ini bagian dari hasil refactor introduce Parameter Object untuk
 * menggantikan parameter yang tadi kebanyakan di orderProcessor
 */
public class ShippingInfo {
    private String address;
    private String city;
    private String postalCode;
    private boolean isExpress;

    public ShippingInfo(String address, String city, String postalCode, boolean isExpress) {
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
        this.isExpress = isExpress;
    }

    public String getAddress()   { return address; }
    public String getCity()      { return city; }
    public String getPostalCode(){ return postalCode; }
    public boolean isExpress()   { return isExpress; }
}
