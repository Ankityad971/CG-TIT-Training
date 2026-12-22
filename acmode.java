
import java.util.Scanner;

public class acmode {

    static void checkMode(String s, int t) {

        if (s.equals("S")) {
            if (t > 28) {
                System.out.println("High Cool");
            }
            else if (t >= 23) {
                System.out.println("Eco Cool");
            }
            else {
                System.out.println("Fan Only");
            }
        }
        else if (s.equals("W")) {
            if (t < 16) {
                System.out.println("High Heat");
            }
            else if (t <= 22) {
                System.out.println("Eco Heat");
            }
            else {
                System.out.println("Fan Only");
            }
        }
        else {
            System.out.println("Invalid Season");
        }
    }

    public static void main(String[] args) {

        Scanner sn = new Scanner(System.in);

        System.out.print("Enter Season: ");
        String s = sn.nextLine();

        System.out.print("Enter Temperature: ");
        int t = sn.nextInt();

        checkMode(s, t);
    }
}
