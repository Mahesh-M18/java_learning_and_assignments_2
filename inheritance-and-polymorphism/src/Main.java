import employee.*;
import employee.Employee;
import employee.Manager;

public class Main {
    public static void main(String[] args) {
        Employee employeeManager = new Manager("Ramesh", 50000);
        Employee employeeDeveloper = new Developer("Suresh", 40000);
        Employee employeeIntern = new Intern("Mahesh",20000);

        System.out.println(employeeManager.getName() + " : " + employeeManager.calculateSalary());
        System.out.println(employeeDeveloper.getName() + " : " + employeeDeveloper.calculateSalary());
        System.out.println(employeeIntern.getName() + " : " + employeeIntern.calculateSalary());
    }
}