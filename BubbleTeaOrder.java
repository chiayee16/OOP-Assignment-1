public class BubbleTeaOrder implements Orderable {
    private String customerName;
    private String drinkName;
    private char cupSize;
    private int iceLevel;
    private double price;
    private int quantity;
    private boolean hasTopping;
    public BubbleTeaOrder() {
        this("Guest", "Milk Tea", 'M', 80, 8.00, 1, false);
    }

    public BubbleTeaOrder(String customerName, String drinkName, char cupSize, 
        int iceLevel, double price, int quantity, boolean hasTopping) {
        setCustomerName(customerName);
        setDrinkName(drinkName);
        setCupSize(cupSize);
        setIceLevel(iceLevel);
        setPrice(price);
        setQuantity(quantity);
        setHasTopping(hasTopping);
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDrinkName() {
        return drinkName;
    }

    public char getCupSize() {
        return cupSize;
    }

    public int getIceLevel() {
        return iceLevel;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean getHasTopping() {
        return hasTopping;
    }

    public void setCustomerName(String customerName) {
        if (customerName != null && !customerName.trim().isEmpty()) {
            this.customerName = customerName;
        }
    }

    public void setDrinkName(String drinkName) {
        if (drinkName != null && !drinkName.trim().isEmpty()) {
            this.drinkName = drinkName;
        }
    }

    public void setCupSize(char cupSize) {
        char selectedSize = Character.toUpperCase(cupSize);
        if (selectedSize == 'S' || selectedSize == 'M' || selectedSize == 'L') {
            this.cupSize = selectedSize;
        }
    }

    public void setIceLevel(int iceLevel) {
        if (iceLevel >= 0 && iceLevel <= 100) {
            this.iceLevel = iceLevel;
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setQuantity(int quantity) {
        if (quantity >= 1) {
            this.quantity = quantity;
        }
    }

    public void setHasTopping(boolean hasTopping) {
        this.hasTopping = hasTopping;
    }

    protected double calculateBasePricePerCup() {
        double cupPrice = price;

        if (cupSize == 'L') {
            cupPrice = cupPrice + 2.00;
        }

        if (hasTopping) {
            cupPrice = cupPrice + 1.50;
        }

        return cupPrice;
    }

    @Override
    public double calculateTotal() {
        return calculateBasePricePerCup() * quantity;
    }

    @Override
    public String getOrderType() {
        return "Regular Bubble Tea";
    }

    public void printReceipt() {
        System.out.println("Order Type : " + getOrderType());
        System.out.println("Customer   : " + customerName);
        System.out.println("Drink      : " + drinkName);
        System.out.println("Cup Size   : " + cupSize);
        System.out.println("Ice Level  : " + iceLevel + "%");
        System.out.println("Topping    : " + (hasTopping ? "Yes" : "No"));
        System.out.println("Quantity   : " + quantity);
        System.out.printf("Total      : RM %.2f%n", calculateTotal());
    }
}
