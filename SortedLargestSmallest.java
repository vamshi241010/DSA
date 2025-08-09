import java.util.Arrays;
import java.util.Scanner;

public class SortedLargestSmallest {
    static void sortedLArgest(int [] a){
        Arrays.sort(a);
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] + " ");
        }
        int [] ar = new int [2];
        ar[0]=a[0];
        ar[1]=a[a.length-1];
        System.out.println("the smallest and largest elements are : ");
        for(int i=0;i<ar.length;i++){
            System.out.println(ar[i]);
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
       sortedLArgest(arr);
      
}
}
