package theBloaters.before;

/**
 * Kelas OrderItem ini bagian dari hasil refactor introduce Parameter Object untuk
 * menggantikan parameter yang tadi kebanyakan di orderProcessor
 */
public class OrderItem {
    private String productName;
    private int    quantity;
    private double price;

    public OrderItem(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity    = quantity;
        this.price       = price;
    }

    public String getProductName() { return productName; }
    public int    getQuantity()    { return quantity; }
    public double getPrice()       { return price; }
}
