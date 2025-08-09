
import java.util.Scanner;

public class Character {
   public static int excel(String data){
    int res = 0;
    int n = data.length();
    for(int i=0;i<data.length();i++){
        res+= ((data.charAt(i)-'A'+1)*((int)Math.pow(26,--n)));

    }
    return res;
   }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String data = "";
        data = sc.next();
        int ans = excel(data);
        System.out.println(ans);
    }
}
