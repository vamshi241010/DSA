import java.util.Scanner;

public class UnboundKnapSack {
    public static int f(int idx,int weight,int []w,int []v,int [][]dp){
        if(idx==0) return (weight/w[0])*v[0];
        if(dp[idx][weight]!=-1)return dp[idx][weight];
        int notPick = f(idx-1, weight, w, v,dp);
        int pick = Integer.MIN_VALUE;
        if(w[idx]<=weight)pick = v[idx] + f(idx, weight-w[idx], w, v,dp);
        return dp[idx][weight] = Math.max(notPick, pick);
    }   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] w = new int[n];
        int [] v = new int[n];
        System.out.println("enter the weight elements : ");
        for(int i=0;i<n;i++){
            w[i] = sc.nextInt();
        }
        System.out.println("enter the values :");
        for(int i=0;i<n;i++){
            v[i] = sc.nextInt();
        }
        System.out.println("enter the max weight of the bag :");
        int W = sc.nextInt();
        int [][] dp = new int [n][W+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<W+1;j++){
                dp[i][j] = -1;
            }
        }
        int count = f(n-1,W,w,v,dp);
        System.out.println(count);
    }
}
