import java.util.Scanner;

public class SpiralOrder {
     static void printArray(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void printSpiral(int [][] arr,int r,int c){
        int topRow = 0,bottomRow = r-1,leftCol = 0 ,rightCol = c-1;
        int totalElements = 0;
        while (totalElements<r*c) { 
           //topRow = leftcolumn to rightcoulmn
           for(int j = leftCol;j<=rightCol;j++){
            System.out.print(arr[topRow][j] + " ");
            totalElements++;
           }
           topRow++;
           //rightcol = toprow to bottomrow
           for(int i = topRow;i<=bottomRow;i++){
            System.out.print(arr[i][rightCol] + " ");
            totalElements++;
           }
           rightCol--;
           //bottomrow = rightcolum to leftcolumn
           for(int j = rightCol;j>=leftCol;j--){
            System.out.print(arr[bottomRow][j] + " ");
            totalElements++;
           }
           bottomRow--;
           //leftcol = bottomrow to toprow 
           for(int i=bottomRow;i>=topRow;i--){
            System.out.print(arr[i][leftCol] + " ");
            totalElements++;
           }
           leftCol++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the matrix row size : ");
        int r1 = sc.nextInt();
        System.out.println("enter the matrix coulmn size : ");
        int c1 = sc.nextInt();
        int [][] arr = new int [r1][c1];
        System.out.println("enter the array elements : " + (r1*c1));
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        printSpiral(arr, r1, c1);
}
}
