import Employee.*;

public class Main {
    public static void main(String[] args) {
        employee manager = new manager("Ramesh", 50000);
        employee developer = new developer("Suresh", 40000);
        employee intern = new intern("Mahesh",20000);

        System.out.println(manager.getName() + " : " + manager.calculateSalary());
        System.out.println(developer.getName() + " : " + developer.calculateSalary());
        System.out.println(intern.getName() + " : " + intern.calculateSalary());
    }
}