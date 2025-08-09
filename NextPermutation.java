import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class NextPermutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[3];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        Queue<List<Integer>> q = new LinkedList<>();
        q.add(new ArrayList<>()); // start with an empty list

        for (int num : arr) {
            int size = q.size();
            while (size-- > 0) {
                List<Integer> oldPerm = q.poll();
                for (int i = 0; i <= oldPerm.size(); i++) {
                    List<Integer> newPerm = new ArrayList<>(oldPerm);
                    newPerm.add(i, num);
                    q.add(newPerm);
                }
            }
        }

        // Print all permutations
        for (List<Integer> perm : q) {
            System.out.println(perm);
        }
    }
}