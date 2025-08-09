import java.util.Scanner;

public class LargestAndSmallest {
    static int [] largestSmallest(int [] arr){
        int [] a = new int [2];
        a[0]=arr[0];
        a[1]=arr[0];
        for(int i=0;i<arr.length;i++){
          if(arr[i]>a[0]){
            a[0]=arr[i];
          }  
           if(arr[i]<a[1]){
            a[1]=arr[i];
          }  
        }
        return a;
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
      
}
}
