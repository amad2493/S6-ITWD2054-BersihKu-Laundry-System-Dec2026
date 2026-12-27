package bersihku;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderManager {
    private final ArrayList<LaundryOrder> orders = new ArrayList<>();

    public void addOrder(LaundryOrder order) throws InvalidInputException {
        if (order == null) throw new InvalidInputException("Cannot save an empty order.");
        if (order.getItems().isEmpty()) throw new InvalidInputException("Add at least one service item before creating the order.");
        orders.add(order);
    }

    public LaundryOrder findOrder(String orderId) {
        if (orderId == null) return null;
        for (LaundryOrder order : orders) {
            if (order.getOrderId().equalsIgnoreCase(orderId.trim())) return order;
        }
        return null;
    }

    public List<LaundryOrder> getOrders() {
        return Collections.unmodifiableList(orders);
    }
}
