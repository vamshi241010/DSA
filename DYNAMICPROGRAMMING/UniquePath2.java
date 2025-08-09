 
import java.util.Scanner;

public class UniquePath2 {
    public static int count(int [][]grid,int [][]dp,int i,int j){
        if(i>=0 && j>=0 && grid[i][j]==-1)return 0;
        if(i==0 && j==0){
            return 1;
        }
        if(i<0 || j<0){
            return 0;
            }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int up = count(grid,dp,i-1,j);
        int down = count(grid,dp,i,j-1);
        return dp[i][j] = up + down;
    }
   public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
        System.out.println("enter the total number of rows : ");
        int n = sc.nextInt();
        System.out.println("enter the total no of columns : ");
        int m = sc.nextInt();
        int[][] grid = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                grid[i][j] = sc.nextInt();
            }
        }
                int [][] dp = new int[n][m];
                for(int i=0;i<n;i++){
                    for(int j=0;j<m;j++){
                        dp[i][j]=-1;
                    }
                }
                int x = count(grid,dp,n-1,m-1);
                System.out.println("the total number of paths are : " + x);
    }
   } 
}
