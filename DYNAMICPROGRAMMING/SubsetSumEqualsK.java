
import java.util.Scanner;

public class SubsetSumEqualsK {
    public static boolean Subset(int idx,int target,int [] arr,boolean [][]dp){
        if(target==0)return true;
        if(idx==0)return arr[0]==target;
        if(dp[idx][target]!=false)return dp[idx][target];
        boolean notPick = Subset(idx-1,target,arr,dp);
        boolean pick = false;
        if(target>=arr[idx]){
            pick = Subset(idx-1,target-arr[idx],arr,dp);
        }
        return dp[idx][target] = pick||notPick;
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array :");
        int n = sc.nextInt();
        System.out.println("enter the target value : ");
        int k = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean [][] dp = new boolean[n+1][k+1];
        boolean ans = Subset(n-1,k,arr,dp);
        System.out.println(ans);
    }
}
