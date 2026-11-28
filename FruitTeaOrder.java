public class FruitTeaOrder extends BubbleTeaOrder {
    private String fruitFlavour;

    public FruitTeaOrder(String customerName, String drinkName, char cupSize, int iceLevel, 
        double price, int quantity, boolean hasTopping, String fruitFlavour) {
        super(customerName, drinkName, cupSize, iceLevel, price, quantity, hasTopping);
        setFruitFlavour(fruitFlavour);
    }

    public String getFruitFlavour() {
        return fruitFlavour;
    }

    public void setFruitFlavour(String fruitFlavour) {
        if (fruitFlavour != null && !fruitFlavour.trim().isEmpty()) {
            this.fruitFlavour = fruitFlavour;
        }
    }

    @Override
    public double calculateTotal() {
        double cupPrice = calculateBasePricePerCup();
        cupPrice = cupPrice + 2.00;
        return cupPrice * getQuantity();
    }

    @Override
    public String getOrderType() {
        return "Fruit Tea";
    }

    @Override
    public void printReceipt() {
        super.printReceipt();
        System.out.println("Fruit      : " + fruitFlavour);
    }
}
