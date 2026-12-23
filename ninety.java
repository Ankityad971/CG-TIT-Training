
import java.util.Scanner;
public class ninety{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int a[][]=new int[3][3];
for(int i=0;i<3;i++){
for(int j=0;j<3;j++){
a[i][j]=sc.nextInt();
}
}
for(int i=0;i<3;i++){
for(int j=i+1;j<3;j++){
int t=a[i][j];
a[i][j]=a[j][i];
a[j][i]=t;
}
}
for(int i=0;i<3;i++){
int l=0,r=2;
while(l<r){
int t=a[i][l];
a[i][l]=a[i][r];
a[i][r]=t;
l++;
r--;
}
}
for(int i=0;i<3;i++){
for(int j=0;j<3;j++){
System.out.print(a[i][j]+" ");
}
System.out.println();
}
}
}
