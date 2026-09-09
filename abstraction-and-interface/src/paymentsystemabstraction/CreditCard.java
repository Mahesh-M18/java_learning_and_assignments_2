package paymentsystemabstraction;

public class CreditCard extends Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}

