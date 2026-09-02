public class AbstractionLearning {
    public static void main(String[] args) {
        Animal animalDog = new Dog(); //polymorphism
        Animal animalCat = new Cat(); //polymorphism

        animalDog.makeSound();
        animalDog.sleep();

        animalCat.makeSound();
        animalCat.sleep();

        Dog dog1 = new Dog();
        dog1.makeSound();
        dog1.sleep();

        Cat cat1 = new Cat();
        cat1.makeSound();
        cat1.sleep();
    }
}

abstract class Animal{
    abstract void makeSound();

    void sleep(){
        System.out.println("Animal is Sleeping");
    }
}

class Dog extends Animal{

    @Override
    void makeSound(){
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal {
    @Override
    void makeSound(){
        System.out.println("Cat meows");
    }
}

/*
Abstraction means hiding unnecessary implementation details and showing only the essential features to the user.

Abstraction allows us to define what an object should do
without forcing the parent class to define exactly how it should do it.

We can achieve abstraction in java in two ways
Abstract classes
Interfaces

Abstract classes
An abstract class is a class that is declared using the abstract keyword.
abstract class Animal { // abstract class
    String name;
    Animal(String name){         // abstract class can have a constructor
        this.name=name;
        System.out.println("Animal constructor");
    }

    abstract void makeSound(); // abstract method

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

An abstract method is a method that has:
a method declaration
but no implementation

abstract void makeSound();
It only says: "Every Animal must have a makeSound() method, but I am not deciding how it should work."

"If a class is abstract, not all its methods must be abstract."

Abstraction + Inheritance + Method Overriding + Polymorphism
These concepts work together very frequently in real Java applications.

the general structure for abstract class is
abstract class ClassName {

    abstract returnType methodName();

    returnType normalMethod() {
        // implementation
    }
}

class ChildClass extends ClassName {

    @Override
    returnType methodName() {
        // implementation
    }
}

Abstract class cannot be instantiated
Animal a = new Animal(); //Not allowed

Child class must implement abstract methods

if the child class is also abstract then there is an exception for above statement
ex - abstract class Dog extends Animal{
}


| Normal Class                                          | Abstract Class                 |
| ----------------------------------------------------- | ------------------------------ |
| Can create objects                                    | Cannot directly create objects |
| Can have normal methods                               | Can have normal methods        |
| Cannot have abstract methods unless class is abstract | Can have abstract methods      |
| Can have constructors                                 | Can have constructors          |
| Can have variables                                    | Can have variables             |
| Can be extended                                       | Can be extended                |


Abstraction vs Encapsulation
Encapsulation → How do I protect the data?
Abstraction → What should I expose and what implementation should I hide?

Abstraction vs Polymorphism
Abstraction - Defines what should be done without necessarily defining how.
Polymorphism - Allows the same method call to behave differently depending on the object.
*/

/*
Abstraction using interface

code in interface_learning file

| Abstract Class                                  | Interface                                   |
| ----------------------------------------------- | ------------------------------------------- |
| Declared using `abstract class`                 | Declared using `interface`                  |
| Class uses `extends`                            | Class uses `implements`                     |
| Can have abstract + concrete methods            | Primarily used to define a contract         |
| Can have instance variables                     | Fields are implicitly `public static final` |
| Can have constructors                           | Cannot have constructors                    |
| A class can extend only one class               | A class can implement multiple interfaces   |
| Useful when classes share common state/behavior | Useful for defining capabilities/contracts  |


Abstract class = common base with shared behavior + some incomplete behavior.

Interface = contract/capability that classes agree to implement.
 */


/*
Use an abstract class when:
The classes have a strong "is-a" relationship and should share common state/implementation.

Example:
Employee
   ↓
Manager
Developer
Intern

They share:
name
salary
employee ID

So an abstract Employee class can make sense.

Use an interface when:
You want to define a capability/contract that potentially unrelated classes can implement.

Example:
Payment
   ↓
CreditCard
PayPal
UPI

ENCAPSULATION
"Protect the data"

INHERITANCE
"Reuse from a parent"

POLYMORPHISM
"One reference, different implementations"

ABSTRACTION
"Hide implementation details"

INTERFACE
"Define a contract/capability"
 */