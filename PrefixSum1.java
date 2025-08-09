import java.util.Scanner;

public class PrefixSum1 {
    static int[] makeprefixSum(int [] arr){
       for(int i=1;i<arr.length;i++){
        arr[i] +=arr[i-1];
       }
       return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        int[] arr = new int[n+1];
        System.out.println("Enter the array elements:");
        for (int i = 1; i < n+1; i++) {
            arr[i] = sc.nextInt();
        }
        int [] prefSum = makeprefixSum(arr);
    System.out.println("enter the number of queries : ");
       int q = sc.nextInt();
       while(q-->0){
        System.out.println("enter the range : ");
        int l=sc.nextInt();
        int r = sc.nextInt();
        int ans = prefSum[r]-prefSum[l-1];
        System.out.println(ans);
       }
    }
}
