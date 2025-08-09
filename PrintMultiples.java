import java.util.Scanner;

public class PrintMultiples {
    static void multiples(int num,int k){
        if(k==0){
            return;
        }
        multiples(num, k-1);
        System.out.print(num*k + ",");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number  : ");
        int num = sc.nextInt();
        System.out.println("enter the range  : ");
        int k = sc.nextInt();
        multiples(num, k);
    }
}
