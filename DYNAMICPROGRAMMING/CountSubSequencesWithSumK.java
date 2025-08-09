import java.util.Scanner;

public class CountSubSequencesWithSumK {
    public static int Count(int idx,int target,int []arr,int [][]dp){
        if(target==0)return 1;
        if(idx==0){
            if(arr[0]==target){
                return 1;
            }
            else{
                return 0;
            }
        }
        if(dp[idx][target]!=-1)return dp[idx][target];
        int notPick = Count(idx-1, target, arr, dp);
        int pick=0;
        if(arr[idx]<=target) {
             pick = Count(idx-1, target-arr[idx], arr, dp);
        }
        return dp[idx][target] = pick+notPick;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count0 = 0;
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            if(arr[i]==0)count0++;
        }
        int k = sc.nextInt();
        int [][] dp = new int[n][k+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<k+1;j++){
                dp[i][j] = -1;
            }
        }
        int count = Count(n-1,k,arr,dp);
        System.out.println((int)(Math.pow(2, count0)*count));
        
    }
}
