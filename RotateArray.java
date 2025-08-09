import java.util.Scanner;

public class RotateArray {
    static void rotateArray(int [] arr,int k){
        int n = arr.length;
        k=k%n;
       int [] ans = new int[n];
      int x=0;
      for(int i=(n-k);i<n;i++){
        ans[x]=arr[i];
        x++;
      }
      for(int i=0;i<(n-k);i++){
        ans[x]=arr[i];
        x++;
      }
      for(int i=0;i<n;i++){
        System.out.println(ans[i]);
      }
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
       System.out.println("enter the number of steps to rotate : ");
       int k=sc.nextInt();
       rotateArray(arr,k);
}
}
