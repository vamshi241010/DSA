import java.util.Stack;

public class displayStack {
    public static void printStackRecursively(Stack<Integer> st){
        if(st.isEmpty())return;
        int top = st.pop();
        System.out.print(top + " ");
        printStackRecursively(st);
        st.push(top);
        System.out.print(st.peek() + " ");
    }
     public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
       // Scanner sc = new Scanner(System.in);
      st.push(1);
      st.push(3);
      st.push(5);
      st.push(7);
      st.push(9);
    //   System.out.println(st);
    //   Stack<Integer> rt = new Stack<>();
    //   while(st.size()>0){
    //     rt.push(st.pop());
    //   }
    //   System.out.println(rt);
    //   while(rt.size()>0){
    //     System.out.print(rt.peek() + " ");
    //     st.push(rt.pop());
    //   }
    //   System.out.println(st);
    //   int n = st.size();
    //   int [] arr = new int[n];
    //  for(int i=n-1;i>=0;i--){
    //     arr[i] = st.pop();
    //  }
    //   for(int i=0;i<n;i++){
    //     System.out.println(arr[i] + " ");
    //     st.push(arr[i]);
    //   }
    //   System.out.println(st);
    printStackRecursively(st);
     }
}
