import java.util.*;
public class AlternateSumSeries {
    static int alternateSum(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
           return -n+alternateSum(n-1);
        }
         return n+alternateSum(n-1);
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int n = sc.nextInt();
        
        int sum = alternateSum(n);
        System.out.println(sum);
    }
}
