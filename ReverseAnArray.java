import java.util.Scanner;

public class ReverseAnArray {
    static void reverseArray(int [] arr){
        int j=arr.length-1;
        int temp=0;
    for(int i=0;i<arr.length/2;i++){
        temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        j--;
        
    }
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] + " ");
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
       reverseArray(arr);
}
}