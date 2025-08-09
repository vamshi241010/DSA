
import java.util.Scanner;

public class Fibonacci {
static int fibonacci(int n){
    if(n==0||n==1){
        return n;
    }
    int prev = fibonacci(n-1);
    int prevprev = fibonacci(n-2);
    
   
return prev+prevprev;
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = fibonacci(n);
        System.out.println(x);
    }
}
