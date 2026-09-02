public class ClassObjectEncapsulationLearning {
    public static void main(String[] args) {
        BankAccountLearning account1 = new BankAccountLearning();
        //account1 is an object
    }
}
class BankAccountLearning{
    //data

    //methods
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
    public BankAccount(String accountHolder, double balance){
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

/*
Encapsulation means bundling data and the methods that operate on that data together inside a class,
while restricting direct access to the data.

Keep data protected inside a class and control how other classes can access or modify it.

This can be done through access modifiers and these topics are done in first assignment

| Modifier    | Same Class | Same Package |          Subclass | Everywhere |
| ----------- | ---------: | -----------: | ----------------: | ---------: |
| `private`   |          ✅ |            ❌ |                ❌* |          ❌ |
| default     |          ✅ |            ✅ | ✅ if same package |          ❌ |
| `protected` |          ✅ |            ✅ |                 ✅ |          ❌ |
| `public`    |          ✅ |            ✅ |                 ✅ |          ✅ |

For encapsulation the most important one is private

Encapsulation - Protecting data and controlling access to it.
Abstraction - Hiding unnecessary implementation details and exposing essential functionality.

Encapsulation doesn't require every field to have a getter and setter
if a field has both getter and setter then why is it private? because using getter and setter we provide controlled
access through validation

ex
public void setage(int age){
    if (age>0 ){
        this.age = age
    }
}

The four main benefits of encapsulation

1. Data hiding
Internal data is protected:

private double balance;

2. Data validation
You can prevent invalid values:

if (amount > 0)

3. Controlled access
You decide what operations are available:

deposit()
withdraw()

4. Maintainability
You can change the internal implementation without changing how other classes use your class.

For example, today:
private double balance;

Maybe later you change how balance is calculated or stored internally.

| OOP Concept       | Main Purpose                                 | Common Java Features                    |
| ----------------- | -------------------------------------------- | --------------------------------------- |
| **Encapsulation** | Protect/control data                         | `private`, getters, setters, methods    |
| **Abstraction**   | Hide implementation complexity               | `abstract`, interfaces                  |
| **Inheritance**   | Reuse/extend existing functionality          | `extends`                               |
| **Polymorphism**  | Same interface/reference, different behavior | Overriding, interface/parent references |

 */