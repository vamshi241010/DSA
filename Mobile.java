
import java.util.Scanner;

public class Mobile {
     
        int price = 60000;
        String brand = "samsung";

    public Mobile(int p,String b) {
        this.price = p;
        this.brand = b;
    }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int price = sc.nextInt();
        String brand = sc.nextLine();
       Mobile m = new Mobile(price,brand);
       System.out.print(m.brand + " a");
    }
}
