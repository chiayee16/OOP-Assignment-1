public class BubbleTeaOrder {
    private String customerName;
    private String drinkName;
    private char cupSize;
    private int iceLevel;
    private double price;
    private int quantity;
    private boolean hasTopping;

    //Constructor
    public BubbleTeaOrder() {
        this.customerName = "Guest";
        this.drinkName = "Milk Tea";
        this.cupSize = 'M';
        this.iceLevel = 80;
        this.price = 8.00;
        this.quantity = 1;
        this.hasTopping = false;
    }

    //Parameterized constructor
    public BubbleTeaOrder(String customerName, String drinkName, char cupSize, int iceLevel, double price, int quantity, boolean hasTopping) {
        this.customerName = customerName;
        this.drinkName = drinkName;
        this.cupSize = cupSize;
        this.iceLevel = iceLevel;
        this.price = price;
        this.quantity = quantity;
        this.hasTopping = hasTopping;
    }

    // Getters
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

    // Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setDrinkName(String drinkName) {
        this.drinkName = drinkName;
    }

    public void setCupSize(char cupSize) {
        this.cupSize = cupSize;
    }

    public void setIceLevel(int iceLevel) {
        if (iceLevel >= 0 && iceLevel <= 100) {
            this.iceLevel = iceLevel;
        }
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setHasTopping(boolean hasTopping) {
    this.hasTopping = hasTopping;
    }

    // Calculate the total order price
    public double calculateTotal() {
    double cupPrice = price;
    if (cupSize == 'L') {
        cupPrice = cupPrice + 2;
    }
    if (hasTopping) {
        cupPrice = cupPrice + 1.50;
    }
    return cupPrice * quantity;
}

    // Print the order receipt
    public void printReceipt() {
        System.out.println("Customer : " + this.customerName);
        System.out.println("Drink : " + this.drinkName);
        System.out.println("Quantity : " + this.quantity);
        System.out.println("Total : RM " + calculateTotal());
    }
}
