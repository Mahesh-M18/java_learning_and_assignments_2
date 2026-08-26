public class class_and_obj_learning {
    public static void main(String[] args) {

    }
}
/*
class
a class is a blueprint/template for creating objects (data + behaviour)

data
acc number
acc holder name
balance

behaviour
deposit money
withdraw money
check balance

object
an object is an actual instance of a class
 */

/*
A basic class can look like:

public class BankAccount {

    // Fields - variables that belong to a object
    private String accountHolder; //we use getter and setter methods to access it
    private double balance; //encapsulation concept
    Encapsulation means: Keep an object's internal data protected and provide controlled ways to interact with it.

              BankAccount
       ┌───────────────┐
       │ balance       │ ← private
       │ accountHolder │ ← private
       └───────┬───────┘
               │
       ┌───────┴────────┐
       ↓                ↓
   deposit()        withdraw()
    public            public



    // Constructor
    A constructor is a special method used when creating an object.
    intializes the object when it's created.
    has the same name as the class
    has no return type
    public BankAccoutn(String accountHolder, double balance){
        this.accountHolder = accountHolder; //this means the current object
        this.balance = balance;
    }
    //java automatically calls "BankAccount()"
    example - BankAccount acc = new BankAccount("Mahesh",10000);


    // Methods
    public void deposit(double amount)
    public void withdrawal(double amount)
    public double getBalance()
    public String getAccountHolder()
}
 */

/*
BankAccount
│
├── Fields
│   ├── accountHolder
│   └── balance
│
├── Constructor
│   └── initializes the object
│
├── Methods
│   ├── deposit()
│   ├── withdraw()
│   ├── getBalance()
│   └── getAccountHolder()
│
└── Encapsulation
    ├── fields → private
    └── operations → public
 */