import java.util.*;

public class vamshi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        
        if (n == 1) {
            System.out.println(0);
            return;
        }

        
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        
        int secondMax = -1;
        for (int num : arr) {
            if (num != max && num > secondMax) {
                secondMax = num;
            }
        }

        
        int count = 0;
        for (int num : arr) {
            if (num == secondMax) {
                count++;
            }
        }

        System.out.println(secondMax);
    }
}