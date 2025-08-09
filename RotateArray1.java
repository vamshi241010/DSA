import java.util.Scanner;

public class RotateArray1 {
     static void printArray(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void swap(int [][] arr,int i,int j){
         int temp = arr[i][j];
        arr[i][j] = arr[j][i];
        arr[j][i] = temp;
    }
     static void transpose1(int [][] arr,int r,int c){
        for(int i=0;i<r;i++){
            for(int j=i;j<c;j++){
               swap(arr,i,j);
            }
        }
    }
   static void rotate(int [] arr){
    int n=arr.length;
   int i=0,j=n-1;
   while(i<j){
    int temp = arr[i];
    arr[i]=arr[j];
    arr[j]=temp;
   }
   }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the row size : ");
        int r = sc.nextInt();
        System.out.println("enter the coulmn size : ");
        int c = sc.nextInt();
        int [][] arr = new int [r][c];
        System.out.println("enter the 1st array elements : " + (r*c));
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        transpose1(arr,r,c);
        // rotate(arr);
        printArray(arr);
    }
}
