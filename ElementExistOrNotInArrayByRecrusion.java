import java.util.Scanner;

public class ElementExistOrNotInArrayByRecrusion {
    static boolean find(int [] arr,int target,int idx){
        //base case
        if(idx==arr.length)  return false; 
        //self work
        if(arr[idx]==target) return true;
        //smaller problem
        return find(arr, target, idx+1);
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
       if(find(arr, k, 0)){
        System.out.println("yes");
       }
       else {
        System.out.println("No");
       }
    }
}
