public class final_learning {
    public static void main(String[] args) {
        final int x=10; // final variable
        System.out.println(x);
        display();
    }
    final static void display(){
        System.out.println("final Method");
    }
}
final class utils{} //final class
/*
final means something cannot be changed further.

It can be applied to:
variables
methods
classes

final variable

final int MAX_VALUE = 100;
Once assigned:
MAX_VALUE = 200; // ❌

Constants
When you have a value that should never change, you often use:
static final

For example:
static final double PI = 3.14159265359;

Why both?
static - One value belongs to the class.
final - That value cannot be changed.

So:
Math.PI
is conceptually a class-level constant.

Naming Constants
Java convention says constants should be written in:
UPPER_CASE_WITH_UNDERSCORES

Examples:
static final double PI = 3.14159;
static final double TAX_RATE = 0.18;
static final int MAX_USERS = 100;

Not:
static final double pi = 3.14159;

final Method
A final method cannot be overridden by a child class.

Example:
class Employee {

    final void companyPolicy() {
        System.out.println("Company policy");
    }
}

Then:
class Manager extends Employee {

    @Override
    void companyPolicy() {   // ❌
    }
}

final Class
A final class cannot be inherited.

Example:
final class MathUtils {
}

Then:
class MyMath extends MathUtils { // ❌
}

This is prohibited.

Why might we want this?
Sometimes we create a class whose design should not be extended or modified through inheritance.

static final Together

public static final double PI = 3.14159;

Break it down:
public
  ↓
accessible from other classes

static
  ↓
belongs to the class

final
  ↓
cannot be changed

| `final variable` | Cannot be reassigned |
| `final method`   | Cannot be overridden |
| `final class`    | Cannot be extended   |


 */