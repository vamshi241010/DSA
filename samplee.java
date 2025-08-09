import java.util.Scanner;

public class samplee {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in) ;
  
 System.out.println("enter the number"); 
 int n = Sc.nextInt();
 int sum1=n%10;
 int sum2=0;
 n/=10;
 while(n>9){
sum2+=(n%10);
n/=10;


 }
sum1+=n%10;
if (sum1==sum2){System.out.println("xylem");}
else System.out.println("phloem");
    }
}
