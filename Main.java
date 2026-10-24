public class Main {
    public static void main(String[] args) {

        // Create an order
        BubbleTeaOrder order = new BubbleTeaOrder(
            "Lim Chia Yee",
            "Brown Sugar Milk Tea",
            'L', 70, 9.00, 2, true
        );

        // Print the receipt
        order.printReceipt();

        // Use a for loop to calculate prices
        for (int cups = 1; cups <= 3; cups++) {
            order.setQuantity(cups);
            System.out.println(
                cups + " cup(s): RM " + order.calculateTotal()
            );
        }

        // Check the order quantity
        if (order.getQuantity() >= 3) {
            System.out.println("Big order");
        } else {
            System.out.println("Small order");
        }

        // Use while loop and switch
        int choice = 1;

        while (choice <= 2) {
            switch (choice) {
                case 1:
                    order.setPrice(8.00);
                    System.out.println("Price updated.");
                    break;

                case 2:
                    order.printReceipt();
                    break;
            }

            choice++;
        }
    }
}
