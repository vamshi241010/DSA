import java.util.Scanner;

public class CherryPicker {
    public static int cherryPicker(int[][] arr, int i, int j1, int j2, int[][][] dp) {
        int n = arr.length;
        int m = arr[0].length;

        // Boundary Conditions
        if (j1 < 0 || j1 >= m || j2 < 0 || j2 >= m) return (int) -1e9;

        // Base Case: Last Row
        if (i == n - 1) {
            if (j1 == j2) return arr[i][j1];
            else return arr[i][j1] + arr[i][j2];
        }

        // Memoization Check
        if (dp[i][j1][j2] != -1) return dp[i][j1][j2];

        int max = Integer.MIN_VALUE;
        int[] dj = {-1, 0, 1};

        // Try all possible moves for j1 and j2
        for (int d1 : dj) {
            for (int d2 : dj) {
                int value = 0;
                if (j1 == j2) value = arr[i][j1];
                else value = arr[i][j1] + arr[i][j2];

                value += cherryPicker(arr, i + 1, j1 + d1, j2 + d2, dp);
                max = Math.max(max, value);
            }
        }

        dp[i][j1][j2] = max;
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int[][][] dp = new int[n][m][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = 0; k < m; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }

        int result = cherryPicker(arr, 0, 0, m - 1, dp);
        System.out.println(result);
    }
}
