import java.util.Scanner;

public class SetIntoTwoSubSetsMinSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = 0;
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            k+=arr[i];
        }
        boolean [][] dp = new boolean[n][k+1];
        for(int i=0;i<n;i++){
            dp[i][0] = true;
        }
       if(arr[0]<=k) dp[0][arr[0]] = true;
       for(int index=1;index<n;index++){
        for(int target =1;target<=k;target++){
            boolean notTake = dp[index-1][target];
            boolean take = false;
            if(arr[index]<=target) take = dp[index-1][target-arr[index]];
            dp[index][target] = take || notTake;
        }
       }
       int min = Integer.MAX_VALUE;
        for(int s1=0;s1<=k/2;s1++){
            if(dp[n-1][s1]==true){
                int s2 = k-s1;
                min = Math.min(min,Math.abs(s2-s1));
            }
        }
        System.out.println(min);
    }
}
