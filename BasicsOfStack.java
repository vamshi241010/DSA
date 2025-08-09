
import java.util.Stack;

public class BasicsOfStack {
    public static void main(String[] args) {
      //  int [] arr = new int[5];
      //ArrayList<Integer> arr = new ArrayList<>();
      Stack<Integer> st = new Stack<>();
      st.push(1);
      st.push(3);
      st.push(5);
      st.push(7);
      st.push(9);
      System.out.println(st.size());
      while(st.size()>1){
        st.pop();
      }
      System.out.println(st.peek());
    }
}
