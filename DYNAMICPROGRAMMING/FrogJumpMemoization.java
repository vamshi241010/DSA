import java.util.Scanner;

public class FrogJumpMemoization {
    public static int stair(int idx,int [] frog,int [] dp){
        if(idx==0)return 0;
        if(dp[idx]!=-1)return dp[idx];
       int left = stair(idx-1,frog,dp) + Math.abs(frog[idx]-frog[idx-1]);
       int right=Integer.MAX_VALUE;
        if(idx>1){
        right = stair(idx-2,frog,dp) + Math.abs(frog[idx]-frog[idx-2]);  
        }
        return dp[idx] = Math.min(left, right);
     }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int [] frog = new int[n];
      for(int i=0;i<n;i++){
        frog[i] = sc.nextInt();
      } 
       int [] dp = new int[n];
       for(int i=0;i<n;i++){
        dp[i] = -1;
       }
       int jump = stair(n-1,frog,dp);
       System.out.println(jump);
    }
}
