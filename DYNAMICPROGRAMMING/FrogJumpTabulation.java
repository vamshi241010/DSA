import java.util.Scanner;

public class FrogJumpTabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] heights = new int[n];
        for(int i=0;i<n;i++){
         heights[i] = sc.nextInt();
        }
     int [] dp = new int[n];
     dp[0] = 0;
     int right = Integer.MAX_VALUE;
     for(int i=1;i<n;i++){
       int left = dp[i-1] + Math.abs(heights[i]-heights[i-1]);
       if(i>1){
        right = dp[i-2] + Math.abs(heights[i]-heights[i-2]);
       }
       dp[i] = Math.min(left,right);
     }
     System.out.println(dp[n-1]);
    }
}
