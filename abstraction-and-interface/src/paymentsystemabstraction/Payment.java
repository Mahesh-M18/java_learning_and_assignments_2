package paymentsystemabstraction;

public abstract class Payment {
    abstract void makePayment(double amount);

    void paymentInfo(){
        System.out.println("Processing Payment");
    }
}
