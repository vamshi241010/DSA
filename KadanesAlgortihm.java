import java.util.Scanner;
public class KadanesAlgortihm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array :");
        int n = sc.nextInt();
        System.out.println("enter the array elements");
        int [] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
          int curSum = 0;
          int maxSum = 0;
        for(int i=0;i<n;i++){
            curSum = Math.max(arr[i],curSum+arr[i]);
            maxSum = Math.max(maxSum,curSum);
        }
        System.out.println("the max sum is :" + maxSum);
    }
}
