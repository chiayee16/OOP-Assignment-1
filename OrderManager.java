import java.util.ArrayList;
public class OrderManager {
    private ArrayList<BubbleTeaOrder> orders;

    public OrderManager() {
        orders = new ArrayList<>();
    }

    public void addOrder(BubbleTeaOrder order) {
        if (order != null) {
            orders.add(order);
        }
    }

    public int getOrderCount() {
        return orders.size();
    }

    public BubbleTeaOrder getOrderAt(int index) {
        if (index >= 0 && index < orders.size()) {
            return orders.get(index);
        }
        return null;
    }

    public double calculateGrandTotal() {
        double grandTotal = 0.0;

        for (BubbleTeaOrder order : orders) {
            grandTotal = grandTotal + order.calculateTotal();
        }

        return grandTotal;
    }
}
