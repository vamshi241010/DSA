import java.util.ArrayList;
import java.util.Scanner;

public class ExistInArrayByArrayList {
    static ArrayList<Integer> find(int [] arr,int target,int idx){
        ArrayList<Integer> ans = new ArrayList<Integer>();
        //base case
        if(idx==arr.length){
             return ans;
             }
             
        //self work
        if(arr[idx]==target) ans.add(idx);
        //smaller problem
        ArrayList<Integer> smallans = find(arr, target, idx+1);
        ans.addAll(smallans);
        return ans;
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
      ArrayList<Integer> ans = find(arr, k, 0);
      for(int i : ans){
        System.out.println(i);
      }
    
    }
}

