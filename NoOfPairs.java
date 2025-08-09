import java.util.Scanner;

public class NoOfPairs {
 static int sumEqualTo(int[] arr,int sum) {
    int count=0;
       for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==sum){
                count++;
            }
        }
       } 
       return count;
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
       System.out.println("enter the sum element");
       int sum=sc.nextInt();
       System.out.println(sumEqualTo(arr,sum));
      
}
}
