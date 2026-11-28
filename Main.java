public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer("Lim Chia Yee", "012-0000000");
        customer.setPhoneNumber("012-3456789");

        System.out.println("===== CUSTOMER DETAILS =====");
        customer.displayCustomer();

        BubbleTeaOrder regularOrder = new BubbleTeaOrder(
                customer.getCustomerName(), "Classic Milk Tea",
                'M', 50, 7.00, 1, false);

        MilkTeaOrder milkOrder = new MilkTeaOrder(
                customer.getCustomerName(), "Brown Sugar Milk Tea",
                'L', 70, 9.00, 2, true, "Oat Milk");

        FruitTeaOrder fruitOrder = new FruitTeaOrder(
                customer.getCustomerName(), "Mango Fruit Tea",
                'M', 30, 7.50, 1, false, "Mango");

        regularOrder.setIceLevel(40);

        OrderManager manager = new OrderManager();
        manager.addOrder(regularOrder);
        manager.addOrder(milkOrder);
        manager.addOrder(fruitOrder);

        if (manager.getOrderCount() > 0) {
            System.out.println("\n===== ALL ORDERS =====");

            for (int i = 0; i < manager.getOrderCount(); i++) {
                BubbleTeaOrder currentOrder = manager.getOrderAt(i);

                if (currentOrder != null) {
                    currentOrder.printReceipt();
                    System.out.println();
                }
            }
        } else {
            System.out.println("There are no orders.");
        }

        System.out.println("===== POLYMORPHISM EXAMPLE =====");
        Orderable selectedOrder = milkOrder;
        System.out.printf("%s total: RM %.2f%n",
                selectedOrder.getOrderType(), selectedOrder.calculateTotal());

        selectedOrder = fruitOrder;
        System.out.printf("%s total: RM %.2f%n",
                selectedOrder.getOrderType(), selectedOrder.calculateTotal());

        double grandTotal = manager.calculateGrandTotal();
        System.out.printf("\nGrand Total: RM %.2f%n", grandTotal);

        Payment payment = new Payment("Cash", 50.00);
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.printf("Amount Paid: RM %.2f%n", payment.getAmountPaid());

        if (payment.isPaymentEnough(grandTotal)) {
            System.out.printf("Change: RM %.2f%n", payment.calculateChange(grandTotal));
            System.out.println("Payment successful.");
        } else {
            System.out.println("Payment is not enough. Please pay the balance.");
        }
    }
}
