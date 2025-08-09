
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TriangleMinSum {
    public static int triangle(List<List<Integer>> arr,int i,int j,int [][] dp){
        if(i==arr.size()-1){
            return arr.get(i).get(j);
            }
            if(dp[i][j]!=-1){
                return dp[i][j];
            }
            int down = arr.get(i).get(j) + triangle(arr,i+1,j,dp);
            int downRight = arr.get(i).get(j) + triangle(arr,i+1,j+1,dp);
            return dp[i][j] = Math.min(down, downRight);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<List<Integer>> arr = new ArrayList<>();
        for(int i=0;i<n;i++){
            arr.add(new ArrayList<>());
                }
    for(int i=0;i<n;i++){
        for(int j=0;j<=i;j++){
            arr.get(i).add(sc.nextInt());
        }
    }
    int [][] dp = new int[n][n];
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            dp[i][j] = -1;
        }
    }
    int min = triangle(arr,0,0,dp);
    System.out.println(min);
}
}
