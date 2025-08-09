import java.util.Scanner;

public class PowerByRecursion {
    static int power(int p,int q){
        if(q==0){
            return 1;
        }
        return p*power(p, q-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int p = sc.nextInt();
        System.out.println("enter the power number : ");
        int q = sc.nextInt();
        int power = power(p, q);
        System.out.println("the power is : " + power);
    }
}
