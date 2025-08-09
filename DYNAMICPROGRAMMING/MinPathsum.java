import java.util.Scanner;

public class MinPathsum {
    public static int minSum(int [][] grid,int i,int j,int [][]dp){
         if(i<0 || j<0){
            return (int)(1e8);
        }
        if(i==0 && j==0){
            return grid[i][j];
        }
        if(dp[i][j]!=-1)return dp[i][j];
        int up = grid[i][j] + minSum(grid, i-1, j,dp);
        int left = grid[i][j] + minSum(grid, i, j-1,dp);
        return Math.min(up,left);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int [][] grid = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                grid[i][j] = sc.nextInt();
            }
        }
        int [][]dp = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j] = -1;
            }
        }
        System.out.println(minSum(grid, n-1, m-1, dp));
    }
}
