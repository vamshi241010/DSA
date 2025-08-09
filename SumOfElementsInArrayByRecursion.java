import java.util.Scanner;

public class SumOfElementsInArrayByRecursion {
    static int sumOfArray(int [] arr,int idx){
        if(idx==arr.length-1){
            return arr[idx];
        }
        return arr[idx]+sumOfArray(arr, idx+1);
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
       int sum = sumOfArray(arr, 0);
       System.out.println(sum);
    }
}
