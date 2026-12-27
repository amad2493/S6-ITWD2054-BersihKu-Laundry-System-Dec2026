package bersihku;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LaundryOrder implements Discountable {
    private static int orderCounter = 1;
    public static final double MEMBER_DISCOUNT_RATE = 0.10;
    public static final double EXPRESS_FEE = 10.00;

    private final String orderId;
    private final Customer customer;
    private final ArrayList<ServiceItem> items;
    private final boolean express;
    private String status;

    public LaundryOrder(Customer customer, boolean express) throws InvalidInputException {
        if (customer == null) throw new InvalidInputException("A customer is required.");
        this.customer = customer;
        this.express = express;
        this.items = new ArrayList<>();
        this.status = "Received";
        this.orderId = String.format("BK%04d", orderCounter++);
    }

    public void addItem(ServiceItem item) throws InvalidInputException {
        if (item == null) throw new InvalidInputException("Service item cannot be empty.");
        items.add(item);
    }

    // Overloaded method: adds a service item and validates that an order has content.
    public void addItem(ServiceItem item, boolean confirmAddition) throws InvalidInputException {
        if (!confirmAddition) throw new InvalidInputException("Service item addition was not confirmed.");
        addItem(item);
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public boolean isExpress() { return express; }
    public String getStatus() { return status; }
    public List<ServiceItem> getItems() { return Collections.unmodifiableList(items); }

    public void setStatus(String status) throws InvalidInputException {
        String[] allowed = {"Received", "In Process", "Ready for Pickup", "Collected"};
        for (String value : allowed) {
            if (value.equals(status)) {
                this.status = status;
                return;
            }
        }
        throw new InvalidInputException("Please select a valid order status.");
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (ServiceItem item : items) {
            subtotal += item.calculateCharge();
        }
        return subtotal;
    }

    @Override
    public double calculateDiscount() {
        return customer.isMember() ? calculateSubtotal() * MEMBER_DISCOUNT_RATE : 0;
    }

    public double calculateExpressFee() { return express ? EXPRESS_FEE : 0; }

    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount() + calculateExpressFee();
    }

    public String generateReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("BERSIHKU LAUNDRY SERVICES SDN. BHD.\n");
        sb.append("----------------------------------------\n");
        sb.append("Order ID : ").append(orderId).append("\n");
        sb.append("Customer : ").append(customer.getName()).append("\n");
        sb.append("Phone    : ").append(customer.getPhone()).append("\n");
        sb.append("Member   : ").append(customer.isMember() ? "Yes" : "No").append("\n");
        sb.append("----------------------------------------\n");
        for (ServiceItem item : items) {
            sb.append(item.getDescription()).append(" - RM")
              .append(String.format("%.2f", item.calculateCharge())).append("\n");
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format("Subtotal         : RM%.2f%n", calculateSubtotal()));
        sb.append(String.format("Member discount  : -RM%.2f%n", calculateDiscount()));
        sb.append(String.format("Express fee      : RM%.2f%n", calculateExpressFee()));
        sb.append(String.format("TOTAL            : RM%.2f%n", calculateTotal()));
        sb.append("Status           : ").append(status).append("\n");
        return sb.toString();
    }
}
