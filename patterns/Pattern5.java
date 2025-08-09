import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print(j);
                }
                for(int k=i+1;k<=n;k++){
                    System.out.print(" ");
                }
                for(int k=n;k>=i+1;k--){
                    System.out.print(" ");
                }
                for(int l=i;l>=1;l--){
                    System.out.print(l);
                }
                System.out.println();
            }
        }
    }
}
