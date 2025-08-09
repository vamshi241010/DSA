
import java.util.Scanner;

public class Pattern7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ascii = 65;
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                char ch = (char)(ascii+j);
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
