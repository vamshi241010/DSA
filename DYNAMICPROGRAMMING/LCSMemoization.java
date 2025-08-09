import java.util.Scanner;
public class LCSMemoization {
    public static int Count(int idx1,int idx2,String s1,String s2,int [][]dp){
        if(idx1==-1||idx2==-1)return 0;
        if(dp[idx1][idx2]!=-1)return dp[idx1][idx2];
        if(s1.charAt(idx1)==s2.charAt(idx2))return dp[idx1][idx2] = 1+ Count(idx1-1, idx2-1, s1, s2,dp);
        else return dp[idx1][idx2] = 0+Math.max(Count(idx1-1, idx2, s1, s2,dp),Count(idx1, idx2-1, s1, s2,dp));
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        int [][] dp = new int[s1.length()][s2.length()];
        for (int[] dp1 : dp) {
            for (int j = 0; j<dp[0].length; j++) {
                dp1[j] = -1;
            }
        }
       System.out.println(Count(s1.length()-1,s2.length()-1,s1,s2,dp));
    }
}