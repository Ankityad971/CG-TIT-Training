
import java.util.Scanner;

public class passFail {
    public static void main(String[] args) {

        Scanner sn = new Scanner(System.in);

        int a = sn.nextInt();
        int b = sn.nextInt();
        int c = sn.nextInt();

        double p = (a + b + c) / 3.0;
        double s = p / 10;

        String r;

        if (a < 40 || b < 40 || c < 40) {
            r = "Fail";
        }
        else if (s >= 8.5 && a >= 50 && b >= 50 && c >= 50) {
            r = "First Division with Distinction";
        }
        else if (s >= 6.0) {
            r = "First Division";
        }
        else if (s >= 4.0) {
            r = "Pass";
        }
        else {
            r = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s",
                p, s, r);
    }
}
