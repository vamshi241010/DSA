import java.util.*;
public class DecimalToBinary {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int ans = 0;
    int pow = 1;
    while(num!=0){
        ans+=((num%2)*pow);
        num/=2;
        pow*=10;
    }
    System.out.println(ans);
 }   
}