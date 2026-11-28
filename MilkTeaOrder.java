public class MilkTeaOrder extends BubbleTeaOrder {
    private String milkType;

    public MilkTeaOrder(String customerName, String drinkName, char cupSize, int iceLevel, 
        double price,int quantity, boolean hasTopping, String milkType) {
        super(customerName, drinkName, cupSize, iceLevel, price, quantity, hasTopping);
        setMilkType(milkType);
    }

    public String getMilkType() {
        return milkType;
    }

    public void setMilkType(String milkType) {
        if (milkType != null && !milkType.trim().isEmpty()) {
            this.milkType = milkType;
        }
    }

    @Override
    public double calculateTotal() {
        double cupPrice = calculateBasePricePerCup();

        if ("Oat Milk".equalsIgnoreCase(milkType)) {
            cupPrice = cupPrice + 1.00;
        }

        return cupPrice * getQuantity();
    }

    @Override
    public String getOrderType() {
        return "Milk Tea";
    }

    @Override
    public void printReceipt() {
        super.printReceipt();
        System.out.println("Milk Type  : " + milkType);
    }
}
