
import java.util.Scanner;

public class GCDByRecursion {
    static int iGCD(int x,int y){
        while(x%y!=0){
            int rem = x%y;
            x=y;
            y=rem;
        }
        return y;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        int y = sc.nextInt();
        
        int ans = iGCD(x, y);
        System.out.println(ans);
    }
}
