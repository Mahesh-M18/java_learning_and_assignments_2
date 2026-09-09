public class StaticLearning {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        System.out.println(Student.count);
    }
}

class Student {
    static int count = 0;

    Student() {
        count++;
    }
}
/*
static belongs to the class, not to individual objects.

class Student {

    String name;
}
Student s1 = new Student();
Student s2 = new Student();

each object has its own name.
s1 → name = Mahesh
s2 → name = Rahul

But suppose we have:

static String college = "ABC College";
Now college belongs to the Student class itself, rather than separately to every Student object.

Static Variable
class Student {

    String name;
    static String college = "ABC College";
}
Student s1 = new Student();
Student s2 = new Student();

s1.name = "Mahesh";
s2.name = "Rahul";

Student.college is shared.

You should generally access static members using the class name:
System.out.println(Student.college);

Static Method //cannot be overriden
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }
}

Calculator.add(10, 20);

Static Methods Can't Directly Access Instance Members
class Test {

    int number = 10;

    static void display() {
        System.out.println(number); // ❌
    }
}

Static Methods Can Access Static Members
class Test {

    static int number = 10;

    static void display() {
        System.out.println(number);
    }
}

| Usage                   | Can it be changed/overridden? | Meaning                                                  |
| ----------------------- | ----------------------------- | -------------------------------------------------------- |
| `static variable`       | ✅ Can be changed              | Belongs to the class                                     |
| `static final variable` | ❌ Cannot be changed           | Class-level constant                                     |
| `static method`         | ❌ Cannot be overridden        | Belongs to the class; can be **hidden** by a child class |
| `static block`          | ❌ Cannot be overridden        | Executes when the class is loaded                        |
| `static class`          | ❌ Cannot be overridden        | A static nested class belongs to the outer class         |


Static Block

A static block is a block of code that runs once when the class is loaded,
before main() or any object is created.

static {
    System.out.println("Static block");
}

It is mainly used for initializing static variables.

Static Class

In Java, a top-level class cannot be static. Only a nested class can be declared static.

class Outer {
    static class Inner {
        // code
    }
}

A static nested class belongs to the outer class, not to an object of the outer class.
It can be created without creating an Outer object:

Outer.Inner obj = new Outer.Inner();
 */
