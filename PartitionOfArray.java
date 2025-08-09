import java.util.Scanner;

public class PartitionOfArray {
    static int[] makeprefixSum(int [] arr){
      int n = arr.length;
        int [] prefix = new int[n];
        prefix[0]=arr[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1]+arr[i];
        }
        return prefix;
    }
     static int[] makeSuffixSum(int [] arr){
        int n = arr.length;
        int [] suffix = new int[n];
        suffix[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            
            suffix[i] = suffix[i+1]+arr[i];
        }
        return suffix;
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
        int [] suffSum = makeSuffixSum(arr);
        for(int i=0;i<n-1;i++){
            if(prefSum[i]==suffSum[i+1]){
                System.out.println("the array can divide into two parts ");
                return;
            }
        }
        System.out.println("cannot divide");
    }
}
