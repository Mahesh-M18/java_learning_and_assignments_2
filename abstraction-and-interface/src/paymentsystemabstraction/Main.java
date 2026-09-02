package paymentsystemabstraction;

public class Main {
    public static void main(String[] args) {
        Payment creditCardPayment = new CreditCard();
        Payment payPalPayment = new PayPal();
        Payment upiPayment = new UPI();

        creditCardPayment.makePayment(40000);
        payPalPayment.makePayment(30000);
        upiPayment.makePayment(20000);
    }
}
