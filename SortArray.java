import java.util.Scanner;

public class SortArray {
    static void sortArray(int [] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count++;
            }
        }
        for(int i=0;i<arr.length;i++){
           if(i<count){
            arr[i]=0;
           }
           else {
            arr[i]=1;
           }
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
       sortArray(arr);
       for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] + " ");
       }
}
}
