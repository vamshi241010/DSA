import java.util.*;
public class BinaryToDecimal {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int ans=0;
    int pow = 1;
    while(num!=0){
        ans+=((num%10)*pow); 
        num/=10;
        pow*=2;       
    }
    System.out.println(ans);
   } 
}
