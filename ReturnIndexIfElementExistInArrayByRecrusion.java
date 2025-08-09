import java.util.Scanner;

public class ReturnIndexIfElementExistInArrayByRecrusion {
    static void find(int [] arr,int target,int idx){
        //base case
        if(idx==arr.length){
             return;
             }
        //self work
        if(arr[idx]==target) System.out.println(idx);;
        //smaller problem
        find(arr, target, idx+1);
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
       System.out.println("enter the target : ");
       int k = sc.nextInt();
      find(arr, k, 0);
    
    }
}

