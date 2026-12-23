
import java.util.Scanner;
public class Saddle{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                a[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            int min=a[i][0],col=0;
            for(int j=1;j<3;j++){
                if(a[i][j]<min){
                    min=a[i][j];
                    col=j;
                }
            }
            int max=1;
            for(int k=0;k<3;k++){
                if(a[k][col]>min){
                    max=0;
                    break;
                }
            }
            if(max==1){
                System.out.println("Saddle Point: "+min+" at (Row "+(i+1)+", Col "+(col+1)+")");
                return;
            }
        }
        System.out.println("No Saddle Point");
    }
}
