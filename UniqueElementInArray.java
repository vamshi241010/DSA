import java.util.Scanner;

public class UniqueElementInArray {
     static void unique(int[] arr) {
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    arr[i]=arr[j]=-1;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                System.out.println("the unique element is : " + arr[i]);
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

      unique(arr);
      
}
}
