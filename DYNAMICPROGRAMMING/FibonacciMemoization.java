import java.util.Scanner;
public class FibonacciMemoization{
    public static int fibon(int n,int []dp){
        if(n<=1)return n;
        if(dp[n]!=-1)return dp[n];
         return dp[n] = fibon(n-1, dp) + fibon(n-2, dp);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dp[] = new int[n+1];
        for(int i=0;i<=n;i++){
            dp[i] = -1;
        }
        int fib = fibon(n,dp);
        System.out.println(fib);
    }
}