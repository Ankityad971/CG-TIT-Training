import java.util.Scanner;

public class overLap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();

        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int f = sc.nextInt();

        int w = Math.min(a, e) - Math.max(x, c);
        int h = Math.min(b, f) - Math.max(y, d);

        if (w > 0 && h > 0) {
            int z = w * h;

            System.out.println("Zones Overlap: Yes | Overlap Area: " + z + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}