package theDispensable.before;

public class OrderService {

    public void processOrder(String customerName, String productName, int quantity, double price) {
        double total = 0;

        if (isValidOrder(quantity, price)) {
            total = quantity * price;
            if (quantity > 10) {
                total = total * 0.9;
            }
        }

        if (isValidName(customerName)) {
            System.out.println("Customer: " + customerName);
            if (customerName.length() > 5) {
                System.out.println("Long customer name");
            }
        }

        if (isValidName(productName)) {
            System.out.println("Product: " + productName);
        }

        printTotal(total);
    }

    private boolean isValidOrder(int quantity, double price) {
        return quantity > 0 && price > 0;
    }

    private boolean isValidName(String name) {
        return name != null && !name.equals("");
    }

    public void printTotal(double total) {
        System.out.println("Total: " + total);
    }
}
