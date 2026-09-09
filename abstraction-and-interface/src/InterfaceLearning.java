public class InterfaceLearning {
    public static void main(String[] args) {
        Payments payment1 = new CreditCardPayment();
        Payments payment2 = new UPIPayment();

        payment1.pay();
        payment2.pay();
    }
}

interface Payments{
    void pay();
}

class CreditCardPayment implements Payments{
    @Override
    public void pay(){
        System.out.println("Paying using credit card");
    }
}

class UPIPayment implements Payments{
    @Override
    public void pay(){
        System.out.println("Paying using UPI");
    }
}
/*
An interface is a blueprint/contract that specifies what a class must do,
 without necessarily specifying how it should do it.

An interface is another way to define a contract.

interface Payment {
    void pay(double amount);
}
This means: Any class that implements Payment must provide pay().
//pay() is a contract which all implemented classes should follow

A class uses: implements for interface instead of extends
implements - CreditCard agrees to follow the contract defined by Payment
class CreditCard implements Payment {

    @Override
    public void pay(double amount) {  // Implementation should be always done in public method
        System.out.println("Paid using Credit Card");
    }
}

//Interface methods are abstract by default
interface Animal {

    void makeSound();
}

The method:
void makeSound();

is implicitly:
public abstract void makeSound();

interface can have variables
But interface variables have special properties.

Example:
interface Vehicle {

    int MAX_SPEED = 120;
}

That variable is automatically: public static final

So:
int MAX_SPEED = 120;

is essentially:
public static final int MAX_SPEED = 120;

Therefore you can access it like:
System.out.println(Vehicle.MAX_SPEED);

But you cannot change it:
Vehicle.MAX_SPEED = 150; // Not allowed

Because final means its value cannot be changed.

Interface cannot have constructors
You cannot create objects directly from a interface
Animal animal = new Animal();//Not allowed
Animal animal = new Dog(); // Allowed
 */


/*
Interface can extend another interface
interface Animal {
    void eat();
}

Then:

interface Dog extends Animal {
    void bark();
}

Now any class implementing Dog must implement both:

class Labrador implements Dog {

    @Override
    public void eat() {
        System.out.println("Eating");
    }

    @Override
    public void bark() {
        System.out.println("Barking");
    }
}

Interface can extend multiple interfaces

interface Flyable {
    void fly();
}
interface Swimmable {
    void swim();
}

interface DuckBehavior extends Flyable, Swimmable {
}

A class can then implement:
class Duck implements DuckBehavior {

    @Override
    public void fly() {
        System.out.println("Flying");
    }

    @Override
    public void swim() {
        System.out.println("Swimming");
    }
}

if a class implementing an interface is declared abstract, it doesn't have to implement all the interface methods immediately.
 */


/*
Interface allows three types of methods
Abstract method
Default method
Static method

interface Animal {

    void makeSound();

    default void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog implements Animal {

    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    //not necessary to implement the default method but can override if needed
    }
}

Animal dog = new Dog();
dog.makeSound();
dog.sleep();

Interfaces can also contain static methods.

Example:
interface Calculator {
    static int add(int a, int b) {
        return a + b;
    }
}

You call it using the interface name:
int result = Calculator.add(10, 20);

//static methods should be called using only the interface name not the object name
because static method belongs to the interface

System.out.println(result);

| Method   | Has body? | Must class implement/override? | Called through |
| -------- | --------- | ------------------------------ | -------------- |
| Abstract | ❌         | Yes                            | Object         |
| Default  | ✅         | No                             | Object         |
| Static   | ✅         | No                             | Interface name |

interface Test {

    void abstractMethod();

    default void defaultMethod() {
        System.out.println("Default");
    }

    static void staticMethod() {
        System.out.println("Static");
    }
}

class Demo implements Test {

    @Override
    public void abstractMethod() {
        System.out.println("Abstract implementation");
    }
}

Demo d = new Demo();

d.abstractMethod();
d.defaultMethod();

Test.staticMethod();

Modern java also allows private methods in interfaces
They're generally used to share implementation between default/static methods inside the interface.

| Relationship          | Keyword      |
| --------------------- | ------------ |
| Class → Class         | `extends`    |
| Class → Interface     | `implements` |
| Interface → Interface | `extends`    |

 */


/*
extends vs implements

Class inheritance
class Manager extends Employee //Manager inherits from Employee.

Interface implementation
class CreditCard implements Payment //CreditCard agrees to follow the Payment contract.

extends
   ↓
"is a"

implements
   ↓
"can do / follows this contract"

For example:
Manager extends Employee
A Manager is an Employee.

CreditCard implements Payment
CreditCard can perform Payment behavior.


| Abstract Class                    | Interface                                 |
| --------------------------------- | ----------------------------------------- |
| Uses `abstract class`             | Uses `interface`                          |
| Class uses `extends`              | Class uses `implements`                   |
| Can have instance fields          | Usually defines behavior/contract         |
| Can have constructors             | Cannot have constructors                  |
| Can have abstract methods         | Can declare abstract methods              |
| Can have concrete methods         | Can have `default`/`static` methods       |
| A class can extend only one class | A class can implement multiple interfaces |


 */

/*
Multiple inheritance

class C extends A, B { //is not allowed
}

but java allows multiple interfaces

A class can implement multiple interfaces:
class PaymentProcessor implements Payment, Refundable {
}

For example:
interface Payment {
    void pay(double amount);
}

interface Refundable {
    void refund(double amount);
}

Then:
class CreditCard implements Payment, Refundable {

    @Override
    public void pay(double amount) {
        System.out.println("Payment: " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund: " + amount);
    }
}

This is Java's way of allowing a form of multiple inheritance of behavior/contracts
without allowing a class to extend multiple classes.
 */

//abstraction is a concept, while abstract classes and interfaces are mechanisms Java provides to implement it.