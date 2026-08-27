import PaymentSystem.*;
public class Main {
    public static void main(String[] args) {

        Payment creditCard = new CreditCard();
        Payment payPal = new PayPal();
        Payment upi = new UPI();

        creditCard.pay(40000);
        payPal.pay(30000);
        upi.pay(20000);
    }
}