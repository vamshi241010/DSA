import java.util.Scanner;

public class MultiplicationOfTwoMatrices {
    static void printArray(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void multiply(int [][] arr,int r1,int c1,int [][] arr2,int r2,int c2){
        if(c1!=r2){
            System.out.println("mutliplication is not possible--wrong dimension ");
        }
        int ans [][] = new int [r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k=0;k<c1;k++){
                    ans[i][j]+=arr[i][k]*arr2[k][j];
                }
            }
        }
        printArray(ans);
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the 1st matrix row size : ");
        int r1 = sc.nextInt();
        System.out.println("enter the 1st matrix coulmn size : ");
        int c1 = sc.nextInt();
        int [][] arr = new int [r1][c1];
        System.out.println("enter the 1st array elements : " + (r1*c1));
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter the 2nd matrix row size : ");
        int r2 = sc.nextInt();
        System.out.println("enter the 2nd matrix coulmn size : ");
        int c2 = sc.nextInt();
         int [][] arr2 = new int [r2][c2];
        System.out.println("enter the 2nd array elements : " + (r2*c2));
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        multiply(arr,r1,c1,arr2,r2,c2);
}
}
