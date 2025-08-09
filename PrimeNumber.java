
import static java.lang.Math.sqrt;
import java.util.Scanner;

public class PrimeNumber {
    public static int prime(int n){
        int y = 2;
        int ans = 0;
        int count =0;
        while(count!=n){
            boolean isPrime = true;
            if(y<=1){
                isPrime = false;
            }
            else{
                for(int i=2;i<=sqrt(y);i++){
                    if(y%i==0){
                        isPrime = false;
                        break;
                    }
                }
            }
           if(isPrime==true){
            count++;
            ans = y;
           }
            y++;
        }
        return ans;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n1 = sc.nextInt();
            int n2 = sc.nextInt();
            int x = prime(n1);
            int y = prime(n2);
            System.out.println("i am the first prime :" + x);
            System.out.println("i am the second prime :" + y);
            System.out.print("answer is : "+((x*y)-1));
        }
    }
}
