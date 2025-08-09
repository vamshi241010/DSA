
import java.util.Scanner;

public class GCDByRecursion2 {
    static int GCD(int x,int y){
        if(y==0){
            return x;
        }
        return GCD(y, x%y);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int ans = GCD(x, y);
        System.out.println(ans);
    }
}
