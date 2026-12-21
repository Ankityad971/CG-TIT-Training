
import java.util.Scanner;

public class TaxCalculation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double inc = sc.nextDouble();
        double tax = 0;

        if (inc <= 300000) {
            tax = 0;

        } else if (inc <= 700000) {
            tax = (inc - 300000) * 0.05;
        } else if (inc <= 1200000) {
            tax = 20000 + (inc - 700000) * 0.10;
        } else {
            tax = 70000 + (inc - 1200000) * 0.15;

        }
        double ce = tax * 0.04;

        double total = tax + ce;
        System.out.println("base tax" + tax);
        System.out.println("total tax" + total);
        System.out.println("the net is " + (inc - total));
        sc.close();

    }
}
