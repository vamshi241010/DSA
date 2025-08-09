import java.util.Scanner;

public class PrintMaxByRecursion {
    static int max(int [] arr,int idx,int mx){
        if(idx==0){
            return Math.max(arr[0], mx);
        }
       mx = Math.max(arr[idx], mx);
       return max(arr, idx-1, mx);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("enter the no of the elements");
       int n= sc.nextInt();
       int arr[] = new int[n];
       System.out.println("enter the array elements");
       for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
       }
       int ans = max(arr,n-1,Integer.MIN_VALUE);
       System.out.println(ans);
       sc.close();
    }
}
