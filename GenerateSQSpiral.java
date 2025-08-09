import java.util.Scanner;

public class GenerateSQSpiral {
     static void printArray(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void printSpiral(int n){
        int r=n;
        int c=n;
        int arr[][] = new int[n][n];
        int topRow = 0,bottomRow = r-1,leftCol = 0 ,rightCol = c-1;
        int totalElements = 0;
        int curr = 0;
        while (totalElements<r*c) { 
           //topRow = leftcolumn to rightcoulmn
           for(int j = leftCol;j<=rightCol &&totalElements<r*c;j++){
           arr[topRow][j] = ++curr;
            totalElements++;
           }
           topRow++;
           //rightcol = toprow to bottomrow
           for(int i = topRow;i<=bottomRow &&totalElements<r*c;i++){
          arr[i][rightCol] = ++curr;
            totalElements++;
           }
           rightCol--;
           //bottomrow = rightcolum to leftcolumn
           for(int j = rightCol;j>=leftCol &&totalElements<r*c;j--){
          arr[bottomRow][j] = ++curr;
            totalElements++;
           }
           bottomRow--;
           //leftcol = bottomrow to toprow 
           for(int i=bottomRow;i>=topRow &&totalElements<r*c;i--){
        arr[i][leftCol] = ++curr;
            totalElements++;
           }
           leftCol++;
        }
        printArray(arr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // System.out.println("enter the matrix row size : ");
        // int r1 = sc.nextInt();
        // System.out.println("enter the matrix coulmn size : ");
        // int c1 = sc.nextInt();
        // int [][] arr = new int [r1][c1];
        // System.out.println("enter the array elements : " + (r1*c1));
        // for(int i=0;i<r1;i++){
        //     for(int j=0;j<c1;j++){
        //         arr[i][j] = sc.nextInt();
        //     }
        // }
    printSpiral(n);
}
}
