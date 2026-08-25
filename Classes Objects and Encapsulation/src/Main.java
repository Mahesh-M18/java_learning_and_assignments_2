import Bank.BankAccount;

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Mahesh", 10000);

        System.out.println("Account Holder : " + acc.getAccountHolder());
        System.out.println("Initial Balance : " + acc.getBalance());

        acc.deposit(5000);
        System.out.println("Balance : " + acc.getBalance());

        acc.withdraw(3000);
        System.out.println("Balance : " + acc.getBalance());
    }
}
