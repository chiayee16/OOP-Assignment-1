public class Payment {
    private String paymentMethod;
    private double amountPaid;

    public Payment(String paymentMethod, double amountPaid) {
        setPaymentMethod(paymentMethod);
        setAmountPaid(amountPaid);
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod != null && !paymentMethod.trim().isEmpty()) {
            this.paymentMethod = paymentMethod;
        }
    }

    public void setAmountPaid(double amountPaid) {
        if (amountPaid >= 0) {
            this.amountPaid = amountPaid;
        }
    }

    public boolean isPaymentEnough(double totalAmount) {
        return amountPaid >= totalAmount;
    }

    public double calculateChange(double totalAmount) {
        if (isPaymentEnough(totalAmount)) {
            return amountPaid - totalAmount;
        }
        return 0.0;
    }
}
