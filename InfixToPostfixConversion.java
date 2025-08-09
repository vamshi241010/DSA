import java.util.Stack;

public class InfixToPostfixConversion {
    
    public static void main(String[] args) {
        String infix = "9-(5+3)*4/6";
        Stack<String> val = new Stack<>();
       Stack<Character> op = new Stack<>();
       for(int i=0;i<infix.length();i++){
        char ch = infix.charAt(i);
        int ascii = (int)ch;
        if(ascii>=48 && ascii<=57){
            String str = "" + ch;
            val.push(str);
        }
        else if(op.isEmpty()|| ch=='('|| op.peek()=='('){
            op.push(ch);
        }
        else if(ch==')'){
            while(op.peek()!='('){
                String v2 = val.pop();
                String v1 = val.pop();
                char o =   op.pop();
               //opval1val2;
               String t = v1 + v2 + o;
               val.push(t);
            }
            op.pop();
        }
        else{
            if(ch=='+'||ch=='-'){
                //work
                String v2 = val.pop();
                String v1 = val.pop();
                char o =   op.pop();
               //opval1val2;
               String t = v1 + v2 + o;
               val.push(t);
                   op.push(ch);
            }
            if(ch=='*'||ch=='/'){
                if(op.peek()=='+'||op.peek()=='-')op.push(ch);
                else{
                    String v2 = val.pop();
                String v1 = val.pop();
                char o =   op.pop();
               //opval1val2;
               String t = v1 + v2 + o;
               val.push(t);
                   op.push(ch);
                }
            }
        }
       }
       while(val.size()>1){
               String v2 = val.pop();
                String v1 = val.pop();
                char o =   op.pop();
               //opval1val2;
               String t = v1 + v2 + o;
               val.push(t);
       }
       String prefix = val.pop();
       System.out.println(prefix);
    }
}
