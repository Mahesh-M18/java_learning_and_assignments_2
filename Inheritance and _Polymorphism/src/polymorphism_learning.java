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

Poly -> Many
Morph -> Forms
One thing can take many forms

The same method call or reference can behave differently depending on the actual object involved.

we can make polymorphism much more powerful by taking parent as the reference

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

runtime polymorphism
Java decides which overridden method to execute at runtime based on the actual object.

runtime polymorphism heavily depends on method overriding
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

/*
Why is parent reference useful?

Imagine you have:
Manager
Developer
Tester
Designer

and all extend:
Employee

You can write:
Employee e1 = new Manager();
Employee e2 = new Developer();
Employee e3 = new Tester();
Employee e4 = new Designer();

Now you can have one method:
void makeEmployeeWork(Employee employee) {
    employee.work();
}

And call:

makeEmployeeWork(new Manager());
makeEmployeeWork(new Developer());
makeEmployeeWork(new Tester());

The method doesn't need to know the specific employee type.

It simply says:

"Give me any Employee."

Then polymorphism determines the appropriate work() implementation.
 */

/*
Compile-time polymorphism / Static polymorphism
It is mainly achieved using method overloading.

For example:
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

Now:
Calculator c = new Calculator();

c.add(10, 20);
c.add(10, 20, 30);
c.add(10.5, 20.5);

Java determines which method to call based on the arguments.

| Compile-time polymorphism       | Runtime polymorphism                      |
| ------------------------------- | ----------------------------------------- |
| Usually method overloading      | Method overriding                         |
| Same class generally            | Parent-child relationship                 |
| Decision at compile time        | Decision at runtime                       |
| Also called static polymorphism | Also called dynamic polymorphism          |
| Parameters differ               | Method signature being overridden is same |


 */

/*
Upcasting
Treating a child-class object as a parent-class reference (Child -> Parent)

Manager manager = new Manager();
Employee employee = manager;
"or"
Employee employee = new Manager();

Manager -> Employee

Downcating
converting a parent reference back to child reference (Parent -> Child)

Employee employee = new Manager();
Manager manager = (Manager) employee;

Employee -> Manager



Employee employee = new Manager();
Manager manager = employee //doesn't compile

You must explicitly tell Java:
"I know that this Employee reference actually points to a Manager."

So:
Manager manager = (Manager) employee;

The syntax is:
ChildType variable = (ChildType) parentReference;


Why is downcasting dangerous?
Because not every Employee is a Manager.

For example:
Employee employee = new Developer();
This is valid.

But:
Manager manager = (Manager) employee;
is not valid, because the actual object is a Developer.

At runtime you'll get:
ClassCastException

So remember:
Downcasting is only safe when the actual object really is an instance of the child type you're casting to.

Safe downcasting example

This is safe:
Employee employee = new Manager();
Manager manager = (Manager) employee;
manager.manageTeam();

 */

/*
What is instanceof?
instanceof is an operator used to check whether an object is an instance of a particular class or interface.

It returns: true or false

Example:
Employee employee = new Manager();
System.out.println(employee instanceof Manager);

Output:
true

Because the actual object is a Manager.

we can use instanceof before downcasting to ensure safe downcasting


instanceof with a parent class

Suppose:
Manager manager = new Manager();

Then:
System.out.println(manager instanceof Manager);

Output:
true

And:
System.out.println(manager instanceof Employee);

also outputs:
true

Because:
Manager IS-A Manager
Manager IS-A Employee

So an object is considered an instance of its own class and its superclass hierarchy.

instanceof with multiple levels
Suppose:
class Employee {
}
class Manager extends Employee {
}
class SeniorManager extends Manager {
}

Now:
SeniorManager sm = new SeniorManager();

Then:
sm instanceof SeniorManager
→ true
sm instanceof Manager
→ true
sm instanceof Employee
→ true

Because:

SeniorManager
      ↓
   Manager
      ↓
   Employee

SeniorManager is an Employee through inheritance.

instanceof also works with interfaces
 */

/*
| Upcasting                                        | Downcasting                            |
| ------------------------------------------------ | -------------------------------------- |
| Child → Parent                                   | Parent → Child                         |
| Usually automatic                                | Must be explicit                       |
| Safe when normal inheritance relationship exists | Can cause `ClassCastException`         |
| No cast syntax usually needed                    | `(ChildType)` required                 |
| Used heavily for polymorphism                    | Used to access child-specific features |
| Example: `Employee e = new Manager();`           | Example: `Manager m = (Manager) e;`    |



public class Main {

    public static void main(String[] args) {

        // UPCASTING
        Employee employee = new Manager();

        employee.work();

        // DOWNCASTING
        Manager manager = (Manager) employee;

        manager.manageTeam();
    }
}


Modern Java syntax for instanceof

Instead of:
if (employee instanceof Manager) {

    Manager manager = (Manager) employee;

    manager.manageTeam();
}

you can write:
if (employee instanceof Manager manager) {

    manager.manageTeam();
}

Here:

Manager manager
is created automatically after the instanceof check succeeds.

This is called pattern matching for instanceof.
 */