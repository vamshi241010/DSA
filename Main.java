import java.util.*;

public class Main {

    public static int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int size = n * n;

        int[] count = new int[size + 1];

        // Count frequency of each value
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = grid[i][j];
                count[val]++;
            }
        }

        int[] ans = new int[2]; // ans[0] = repeated, ans[1] = missing
        for (int i = 1; i <= size; i++) {
            if (count[i] == 0)
                ans[1] = i;
            if (count[i] > 1)
                ans[0] = i;
        }

        return ans;
    }

    public static void main(String[] args) {
        // Sample input grid
        int[][] grid = {
            {1, 3},
            {2, 2}
        };

        int[] result = findMissingAndRepeatedValues(grid);

        System.out.println("Repeated value: " + result[0]);
        System.out.println("Missing value: " + result[1]);
    }
}
