
import java.util.Scanner;

public class MaxSumOfNonAdjacent{
    public static int Sum(int idx,int [] arr,int [] dp){
        int n = arr.length;
        if(idx==0)return arr[idx];
        if(idx<0)return 0;
        if(dp[idx]!=-1)return dp[idx];
        int pick = arr[idx] + Sum(idx-2,arr,dp);
        int notPick = 0 + Sum(idx-1,arr,dp);
        return dp[idx] = Math.max(pick,notPick);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int [] dp = new int[n];
        for(int i=0;i<n;i++){
            dp[i] = -1;
        }
        int maxSUm = Sum(n-1,arr,dp);
        System.out.println(maxSUm);
    }
}