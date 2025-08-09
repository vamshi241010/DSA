import java.util.Scanner;
public class Xylem {
    public static void main(String[] args) {
      int n;
      Scanner sc = new Scanner(System.in);
      int sum1=0;
      int sum2 = 0;
      n = sc.nextInt();
      while(n>0){
        sum1+=n%10;
        n=n/10;
        sum2+=n%10;
        n=n/10;
      } 
      System.out.println(sum1==sum2); 
    }
}
