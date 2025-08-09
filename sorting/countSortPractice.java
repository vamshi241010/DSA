import java.util.Arrays;
import java.util.Scanner;

public class countSortPractice {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
    int n =sc.nextInt();
    int [] arr = new int[n];
    for(int i=0;i<n;i++){
      arr[i] = sc.nextInt();
    }
    int [] count = new int[n+1];
    for(int i=0;i<n;i++){
        count[arr[i]]++;
    }
    int k=0;
    for(int i=0;i<count.length;i++){
        for(int j=0;j<count[i];j++){
            arr[k++] = i;
        }
    }
    System.out.print(Arrays.toString(arr) + " ");
    }
}
