import java.util.Scanner;

public class SumOfDigitsByRecursion {
    static int sum(int n){
        //base case
        if(n>=0&&n<=9){
            return n;
        }
        //sub problem
    return (n%10)+sum(n/10);  
    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number : ");
    int n = sc.nextInt();
    int sum =sum(n);
    System.out.println(sum);
    }
}
