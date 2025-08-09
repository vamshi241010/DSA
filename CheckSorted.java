import java.util.Scanner;

public class CheckSorted {
    static boolean sorted(int [] arr){
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
              return false;
            }
        }
        return true;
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
       System.out.println(sorted(arr));
    }
}
