import java.util.Scanner;
public class timeCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int h=22,m=45,t=195;
        int total=h*60+m+t;

        int day=total/1440;

        int rem=total%1440;

        int ah=rem/60;
        int am=rem%60;
        System.out.println("total time is : " + ah + ":" + am + " (+ " + day + " day)");
    }
}
