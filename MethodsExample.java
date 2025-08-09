import java.util.*;
class Algebra{
  int sum(int a,int b){
    int ans = a+b;
    return ans;
  }
}

public class MethodsExample {
    public static void main(String[] args) {
       Algebra obj = new Algebra();
       Scanner sc = new Scanner(System.in); 
       int x = sc.nextInt();
       int y = sc.nextInt();
       System.out.println(obj.sum(x,y));
    }
}
