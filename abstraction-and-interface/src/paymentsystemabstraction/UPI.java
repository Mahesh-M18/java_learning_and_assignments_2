package paymentsystemabstraction;

public class UPI extends Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}
