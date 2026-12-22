
import java.util.Scanner;

public class water {
    public static void main(String[] args) {

        Scanner sn = new Scanner(System.in);

        int n = sn.nextInt();

        double bill;

        if (n <= 20) {
            bill = n * 15;
        }
        else if (n <= 50) {
            bill = 20 * 15 + (n - 20) * 28;
        }
        else {
            bill = 20 * 15 + 30 * 28 + (n - 50) * 42;
        }

        double rebate = n < 15 ? 100 : 0;
        double levy = n > 60 ? bill * 12 / 100 : 0;

        double total = bill - rebate + levy;

        System.out.printf("Usage Charge: Rs %.2f | ", bill);
        System.out.printf("Levy (12%%): Rs %.2f | ", levy);
        System.out.printf("Total: Rs %.2f", total);
    }
}
