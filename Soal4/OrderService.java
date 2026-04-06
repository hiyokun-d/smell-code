package theCouplers.before;

class OrderService {

    public void printOrder(Order order) {
        Customer customer = order.getCustomer();

        System.out.println("Customer City: " + customer.getCity());

        double total = order.getPrice() * order.getQuantity();

        if (customer.getName() != null && !customer.getName().isEmpty()) {
            System.out.println("Customer: " + customer.getName());
        }

        System.out.println("Total: " + total);

        if (customer.getEmail() != null) {
            System.out.println("Send email to: " + customer.getEmail());
        }
    }
}
