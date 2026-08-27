public class static_learning {
    static void main(String[] args) {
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

Static Method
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


 */
