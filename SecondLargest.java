import java.util.Scanner;

public class SecondLargest {
   static int Max(int [] arr){
    int max = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max = arr[i];
        }
    }
    return max;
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

     int max = Max(arr);
     for(int i=0;i<arr.length;i++){
        if(arr[i]==max){
            arr[i]= Integer.MIN_VALUE;
        }
     }
    int second_max = Max(arr);
    System.out.println("the second max is : " + second_max);  
}
}
