import java.util.Scanner;

public class quat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = (b * b) - (4 * a * c);

        double r1 = 0;
        double r2 = 0;

        if (d >= 0) {
            r1 = (-b + Math.sqrt(d)) / (2 * a);
            r2 = (-b - Math.sqrt(d)) / (2 * a);
        }

        System.out.printf("Discriminant: %.2f", d);

        if (d > 0) {
            System.out.println(" | Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f", r1, r2);
        }
        else if (d == 0) {
            System.out.println(" | Nature: One Repeated Real Root");
            System.out.printf("Root: %.2f", r1);
        }
        else {
            System.out.println(" | Nature: Complex (No Real Roots)");
        }
    }
}