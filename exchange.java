import java.util.Scanner;
class exchange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int f = sc.nextInt();
        int c = p - f;

        int a = c / 500;
        c = c % 500;
        int b = c / 200;
        c = c % 200;
        int d = c / 100;
        c = c % 100;
        int e = c / 50;
        c = c % 50;
        int g = c / 20;
        c = c % 20;
        int h = c / 10;
        c = c % 10;
        int i = c / 5;
        c = c % 5;
        int j = c / 2;
        c = c % 2;
        int k = c / 1;

        if (a > 0) System.out.println("500x" + a );
        if (b > 0) System.out.println("200x" + b);
        if (d > 0) System.out.println("100x" + d);
        if (e > 0) System.out.println("50x" + e );
        if (g > 0) System.out.println("20x" + g);
        if (h > 0) System.out.println("10x" + h);
        if (i > 0) System.out.println("5x" + i );
        if (j > 0) System.out.println("2x" + j );
        if (k > 0) System.out.print("1x" + k);
    }
}