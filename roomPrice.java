

import java.util.Scanner;

public class roomPrice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String r = sc.next();
        int n = sc.nextInt();
        int p = sc.nextInt();
        int w = sc.nextInt();
        int b = sc.nextInt();

        double a = 0;

        if (r.equals("S")) {
            a = 2500;
        } else if (r.equals("D")) {
            a = 4000;
        } else if (r.equals("U")) {
            a = 7000;
        }

        if (p == 1) {
            a = a + a * 25 / 100;
        }

        if (w == 1) {
            a = a + 500;
        }

        if (b == 1) {
            a = a + 350;
        }

        double t = a * n;

        System.out.printf("Nightly Rate : Rs %.2f%n", a);
        System.out.printf("%d-Night Total: Rs %.2f", n, t);
    }
}