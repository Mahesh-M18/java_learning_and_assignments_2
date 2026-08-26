package Employee;

public class manager extends employee {

    public manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * 1.2;
    }
}
