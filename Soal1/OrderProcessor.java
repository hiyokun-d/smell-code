package theBloaters.before;

/**
 * SMELL CODE: Long Method, Long Parameter List, Primitive Obsession
 */
public class OrderProcessor {
    public void processOrder(CustomerInfo customer, ShippingInfo shipping,
                             OrderItem item, boolean isMember) {
        if (!validateCustomer(customer)) return;

        double total = calculateTotal(item, isMember, shipping.isExpress());

        printInvoice(customer, shipping, item, total);
        sendNotification(customer);
    }

    private boolean validateCustomer(CustomerInfo customer) {
        if (customer.getName() == null || customer.getName().isEmpty()) {
            System.out.println("Invalid customer name");
            return false;
        }
        if (customer.getEmail() == null || !customer.getEmail().contains("@")) {
            System.out.println("Invalid email");
            return false;
        }
        return true;
    }

    private double calculateTotal(OrderItem item, boolean isMember, boolean isExpress) {
        double total = item.getPrice() * item.getQuantity();
        if (isMember) {
            total = total * 0.9;
        }
        total += isExpress ? 20 : 10;
        return total;
    }

    private void printInvoice(CustomerInfo customer, ShippingInfo shipping,
                              OrderItem item, double total) {
        System.out.println("===== INVOICE =====");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Email: "    + customer.getEmail());
        System.out.println("Phone: "    + customer.getPhone());
        System.out.println("Address: "  + shipping.getAddress() + ", "
                                        + shipping.getCity()    + ", "
                                        + shipping.getPostalCode());
        System.out.println("Product: "  + item.getProductName());
        System.out.println("Quantity: " + item.getQuantity());
        System.out.println("Price: "    + item.getPrice());
        System.out.println("Total: "    + total);
    }

    private void sendNotification(CustomerInfo customer) {
        if (customer.getEmail() != null) {
            System.out.println("Sending email to " + customer.getEmail());
        }
        if (customer.getPhone() != null) {
            System.out.println("Sending SMS to " + customer.getPhone());
        }
    }
}
