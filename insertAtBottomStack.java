import java.util.Scanner;
import java.util.Stack;

public class insertAtBottomStack {
    public static void insertAtBottom(Stack<Integer> gt,int val,int idx){
        Stack<Integer> x = new Stack<>();
        while(gt.size()>idx){
            x.push(gt.pop());
        }
        x.push(val);
        while(x.isEmpty()){
            gt.push(x.pop());
        }
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        try (Scanner sc = new Scanner(System.in)) {
            st.push(1);
            st.push(3);
            st.push(5);
            st.push(7);
            st.push(9);
            int idx = sc.nextInt();
            int val = sc.nextInt();
            insertAtBottom(st,val,idx);
            System.out.println(st);
        }
    }
}
