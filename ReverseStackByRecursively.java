import java.util.Stack;

public class ReverseStackByRecursively {
    public static void insertAtBottomStack(Stack<Integer> st,int val){
        Stack<Integer> gt = new Stack<>();
        while(!st.isEmpty()){
            gt.push(st.pop());
        }
        st.push(val);
        while(!gt.isEmpty()){
            st.push(gt.pop());
        }
    }
    public static void reverse(Stack<Integer> st){
        if(st.size()==1)return;
        int top = st.pop();
        reverse(st);
        insertAtBottomStack(st,top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
            st.push(1);
            st.push(3);
            st.push(5);
            st.push(7);
            st.push(9);
            System.out.println(st);
            reverse(st);
            System.out.println(st);
    }
}
