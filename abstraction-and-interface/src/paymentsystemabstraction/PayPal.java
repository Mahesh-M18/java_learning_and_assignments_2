package paymentsystemabstraction;

public class PayPal extends Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using PayPal");
    }
}
