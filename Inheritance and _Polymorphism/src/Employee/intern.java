package Employee;

public class intern extends employee {

    public intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary();
    }
}
