import java.util.Scanner;

public class ArrayPrintingByRecursion {
    static void printArray(int [] arr,int idx){
        if(idx<0){
            return;
        }
        printArray(arr, idx-1);
        System.out.print(arr[idx] + " ");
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
       printArray(arr, n-1);
       sc.close();
    }
}
