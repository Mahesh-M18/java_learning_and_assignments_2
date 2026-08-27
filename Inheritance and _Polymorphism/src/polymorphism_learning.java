public class polymorphism_learning {
    public static void main(String[] args) {
        PolyEmployee employee1 = new PolyManager();
        PolyEmployee employee2 = new PolyDeveloper();
        // Refernce (PolyEmployee)   Object(PolyManager,PolyDeveloper)
        employee1.work();
        employee2.work();
    }
}

class PolyEmployee {

    void work() {
        System.out.println("Employee working");
    }
}

class PolyManager extends PolyEmployee {

    @Override
    void work() {
        System.out.println("Manager managing");
    }
}

class PolyDeveloper extends PolyEmployee {

    @Override
    void work() {
        System.out.println("Developer coding");
    }
}
/*
Polymorphism - Allows the same method call to behave differently depending on the object.


class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {

    @Override
    void work() {
        System.out.println("Manager is managing the team");
    }
}

This is called method overriding.
The child replaces the inherited implementation with its own.

@Override is written above an overriden method.
// it tells java that I intend to override a method from parent class

polymorphism means many forms

Runtime polymorphism in Java, also called dynamic polymorphism
or dynamic method dispatch, is a process where a call to an overridden method is resolved at runtime
 */

/*
Overloading v/s Overriding

Overloading - Same class, same method name, different parameters.
add(int a, int b)
add(int a, int b, int c)

Overriding - Parent and child have the same method signature, and the child provides a new implementation.
Employee.calculateSalary()
Manager.calculateSalary()

Overloading  → same class → different parameters
Overriding   → parent/child → same method signature
 */

/*
Assignment hierarchy

Employee
│
├── Common data
│   ├── name
│   └── baseSalary
│
└── Common behavior
    └── calculateSalary()
           │
           ├───────────────┐
           ↓               ↓
       Manager         Developer
       +20%             +10%
           │
           └───────────────┐
                           ↓
                         Intern
                         +0%

Inheritance gives us code reuse.

Overriding gives us specialized behavior.

Polymorphism lets us treat all of them as Employees while still getting their specialized behavior.
 */