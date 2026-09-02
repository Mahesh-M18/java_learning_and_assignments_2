public class InheritanceLearning {
    public static void main(String[] args) {
        ManagerLearning employeeManagerLearning = new ManagerLearning("Mahesh", 50000, "Development");
        employeeManagerLearning.displayDetails();
    }
}

class EmployeeLearning {

    String name;
    double salary;

    EmployeeLearning(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}


class ManagerLearning extends EmployeeLearning {

    String department;

    ManagerLearning(String name, double salary, String department) {

        // Calls the Employee constructor
        super(name, salary);

        this.department = department;
    }
}
/*
Inheritance - A child class can acquire properties and methods from a parent class.

class Manager extends Employee{ // extends keyword
}

The class being inherited from is called the: Parent / Superclass / Base class
The class that inherits is called: Child / Subclass / Derived class

class Employee {
}

class Manager extends Employee {
}

Employee → Parent
Manager  → Child

The child gets access to the inherited members according to their access modifiers.
This is why inheritance helps avoid duplication.
 */

/*
super keyword

The super keyword refers to the parent class.
It is especially useful for calling the parent constructor or parent method.

super refers to the immediate parent class.

It is mainly used for three things:
super.variable
super.method()
super()

| `this`                                   | `super`                            |
| ---------------------------------------- | ---------------------------------- |
| Refers to current object/current class   | Refers to immediate parent class   |
| `this.variable`                          | `super.variable`                   |
| `this.method()`                          | `super.method()`                   |
| `this()` calls current class constructor | `super()` calls parent constructor |


super() — Parent Constructor

class Employee {

    Employee(String name) {
        System.out.println("Employee constructor");
    }
}

class Manager extends Employee {

    Manager(String name) {
        super(name);
        System.out.println("Manager constructor");
    }
}

Manager manager = new Manager("Mahesh");
Employee constructor
Manager constructor


class Vehicle {
    int maxSpeed = 120;
}

class Car extends Vehicle {
    int maxSpeed = 180;

    void display() {
        // Prints the maxSpeed of the parent class (Vehicle)
        System.out.println("Parent Speed: " + super.maxSpeed);
        // Prints the maxSpeed of the current class (Car)
        System.out.println("Child Speed: " + maxSpeed);
    }
}

 */

/*
extends keyword is used to implement inheritance

inheritance is an "is-a" relationship
dog is-a Animal
Manager is-a Employee

Types of inheritance in Java
There are several common structures.

1. Single inheritance
One parent → one child.

Animal
   |
   ↓
 Dog

Example:
class Animal {
}
class Dog extends Animal {
}

2. Multilevel inheritance
Parent → child → grandchild.

Animal
   |
   ↓
Mammal
   |
   ↓
Dog

Example:
class Animal {
}
class Mammal extends Animal {
}
class Dog extends Mammal {
}

Dog can inherit accessible members from both Mammal and Animal.

3. Hierarchical inheritance
One parent → multiple children.

          Animal
         /      \
        /        \
      Dog        Cat

Example:
class Animal {
}
class Dog extends Animal {
}
class Cat extends Animal {
}

4. Multiple inheritance
Multiple parents → one child.

For example:
    Animal     Pet
       \       /
        \     /
          Dog

Java does not support multiple inheritance through classes.
This is not allowed:

class Dog extends Animal, Pet { ❌
}

But Java achieves multiple inheritance of type/contracts using interfaces:

interface Animal {
    void eat();
}
interface Pet {
    void play();
}
class Dog implements Animal, Pet {

    public void eat() {
        System.out.println("Eating");
    }

    public void play() {
        System.out.println("Playing");
    }
}

This is one of the important reasons interfaces are useful.

*/

/*
What members can be accessed through a parent reference?
Suppose:
class Employee {
    void work() {
    }
}

and:

class Manager extends Employee {
    void manageTeam() {
    }
}

Now:
Employee employee = new Manager();

You can do:
employee.work();       // ✅

But:
employee.manageTeam(); // ❌

Why?
Because the reference type is Employee.
Employee doesn't define manageTeam().
Even though the actual object is a Manager.
This is the same concept we discussed with interface references.


Constructor execution order
Suppose:
class Animal {
    Animal() {
        System.out.println("Animal");
    }
}
class Mammal extends Animal {
    Mammal() {
        System.out.println("Mammal");
    }
}
class Dog extends Mammal {
    Dog() {
        System.out.println("Dog");
    }
}

Now:
Dog dog = new Dog();

Output:
Animal
Mammal
Dog

Why?
Constructors execute from:
Topmost parent
      ↓
Child
      ↓
Grandchild

So:
Animal constructor
        ↓
Mammal constructor
        ↓
Dog constructor

Java automatically inserts:
super();

if the child constructor doesn't explicitly call another constructor using super(...).
For example:
class Manager extends Employee {
    Manager() {
        System.out.println("Manager");
    }
}

is conceptually:
class Manager extends Employee {
    Manager() {
        super();
        System.out.println("Manager");
    }
}

But there's an important condition:
The parent must have an accessible no-argument constructor.

constructors are not inherited, they are called using super()
 */