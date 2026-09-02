import utility.MathUtils;

public class Main {
    public static void main(String[] args) {

        System.out.println("PI = " + MathUtils.PI);
        System.out.println("E + "+ MathUtils.E);

        System.out.println("Addition : " + MathUtils.add(10,5));
        System.out.println("Subtraction : " + MathUtils.sub(10,5));
        System.out.println("Multiplication : " + MathUtils.mul(10,5));
        System.out.println("Division : " + MathUtils.div(10,5));
        System.out.println("Square : " + MathUtils.square(5));

    }
}