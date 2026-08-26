public class inheritance_learning {
    public static void main(String[] args) {
        Manager manager = new Manager("Mahesh", 50000, "Development");
        manager.displayDetails();
    }
}

class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}


class Manager extends Employee {

    String department;

    Manager(String name, double salary, String department) {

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
