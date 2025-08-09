import java.util.Scanner;

public class MinInsertAndDelToConverts1TOs1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        int n = s1.length();
        int m = s2.length();
        int [][]dp = new int[n+1][m+1];
        for(int i=0;i<=n;i++)dp[i][0] = 0;
        for(int j=0;j<=m;j++)dp[0][j] = 0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        int x = n-dp[n][m];
        int y = m-dp[n][m];
        System.out.println("the deletions to make in first string is " + x + " and the deletions is second string is " + y + " and the total insertions and deletions are "+  (x+y));
    }
}
