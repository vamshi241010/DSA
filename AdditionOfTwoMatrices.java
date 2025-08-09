import java.util.Scanner;

public class AdditionOfTwoMatrices {
    static void add(int [][] arr,int [][] arr2,int r,int c){
        int [][] sum = new int [r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                sum[i][j] = arr[i][j]+arr2[i][j];
            }
        }
        printArray(sum);
    }
     static void printArray(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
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
         int [][] arr2 = new int [r][c];
        System.out.println("enter the 2nd array elements : " + (r*c));
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        add(arr,arr2,r,c);
    }
}
