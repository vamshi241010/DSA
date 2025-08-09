import java.util.Scanner;
import java.util.Stack;

public class moveStackInSameOrder {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Scanner sc = new Scanner(System.in);
      st.push(1);
      st.push(3);
      st.push(5);
      st.push(7);
      st.push(9);
    //     System.out.println("enter the number of elements : ");
    //  int n = sc.nextInt();
    //  for(int i=1;i<=n;i++){
    //     System.out.printf("enter the %d element : ",i);
    //     int x = sc.nextInt();
    //     st.push(x);
    //  }
     System.out.println(st);
    //reverse order
    Stack<Integer> rt = new Stack<>();
    while(st.size()>0){
        rt.push(st.pop());
    }
    System.out.println(rt);
    //original stack
    Stack<Integer> gt = new Stack<>();
    while(rt.size()>0){
        gt.push(rt.pop());
    }
    System.out.println(gt);
    }
}
