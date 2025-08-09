
import java.util.Scanner;

public class PrintNInreasing {
     static void printNReverse(int n){
       if(n==1){
        System.out.println(n + " ");
        return;
       }
       System.out.print(n + " ");
       printNIncreasing(n-1);
        
    }
     static void printNIncreasing(int n){
       if(n==1){
        System.out.print(n + " ");
        return;
       }
       printNIncreasing(n-1);
        System.out.print(n + " ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printNIncreasing(n);
    }
    

}
