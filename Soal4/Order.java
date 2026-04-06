package theCouplers.before;

class Order {
    private Customer customer;
    private double   price;
    private int      quantity;

    public Order(Customer customer, double price, int quantity) {
        this.customer = customer;
        this.price    = price;
        this.quantity = quantity;
    }

    public Customer getCustomer() { return customer; }
    public double   getPrice()    { return price; }
    public int      getQuantity() { return quantity; }
}
