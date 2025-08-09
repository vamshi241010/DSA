
import java.util.Scanner;
import java.util.Stack;

public class MinBracketsRemovedToBalance {
    public static int isBalanced(String str){
        if(str.length()==0)return -1;
        Stack<Character> st = new Stack<>();
        int n = str.length();
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            if(ch=='('){
                st.push(ch);
            }
            else{//ch == ')'
            if(st.isEmpty())st.push(ch);
                if(st.peek()=='('){
                    st.pop();
                }
            }
        }
        return st.size();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string brackets : ");
        String str = sc.nextLine();
        System.out.println(isBalanced(str));
    }
}
