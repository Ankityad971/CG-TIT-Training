
import java.util.Scanner;
public class kadane{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int max = solu(a);
        System.out.println(max);
    }

    public static int  solu(int [] a){
        int n= a.length;

        int sum=a[0],max=a[0];
        for(int i=1;i<n;i++){
            sum=Math.max(a[i],sum+a[i]);
            max=Math.max(max,sum);
        }
        return sum;

    }
}
