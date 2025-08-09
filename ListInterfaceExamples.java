import java.util.*;

public class ListInterfaceExamples {
    static void ArrayListExamples(){
        Stack<String> st =new Stack<>();
        st.push("pw skills");
        st.push("hello");
        st.pop();
        System.out.println(st.size());
        System.out.println(st.peek());
        System.out.println(st.empty());
        
    }
    public static void main(String[] args) {
        ArrayListExamples();
    }
}
