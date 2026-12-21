import java.util.Scanner;

public class loanAproove {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int c = sc.nextInt();
        int i = sc.nextInt();
        int d = sc.nextInt();

        if (c < 600) {
            System.out.println(" Rejected");
        }
        else if (c >= 750 && d <= 40) {
            System.out.println(" Approved (Prime 9.0%)");
        }
        else if (c >= 600 && c <= 749 && d <= 35 && i >= 400000) {
            System.out.println("Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Manual Review");
        }
    }
}