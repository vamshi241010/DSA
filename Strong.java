
import java.util.Scanner;


public class Strong {
    public static int fact(int y){
        int factorial = 1;
        for(int i=1;i<=y;i++){
            factorial = factorial*i;
        }
        return factorial;
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            int dup = num;
            int ans = 0;
            while(num!=0){
                int x = num%10;
                ans = ans + fact(x);
                num=num/10;
            }
            if(dup ==ans){
                System.out.println("yes");
            }
            else System.out.println("no");
        
    }
}
