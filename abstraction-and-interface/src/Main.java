import paymentsystem.*;

public class Main {
    public static void main(String[] args) {

        Payment creditCardPayment = new CreditCard();
        Payment payPalPayment = new PayPal();
        Payment upiPayment = new UPI();

        creditCardPayment.pay(40000);
        payPalPayment.pay(30000);
        upiPayment.pay(20000);
    }
}