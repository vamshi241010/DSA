import java.util.ArrayList;

public class SubSequence {
    static ArrayList<String> subSequence(String s){
        
        ArrayList<String> ans = new ArrayList<>();
        if(s.length()==0){
            ans.add("");
            return ans;
        }
        //base case
        //small problem
        char ch = s.charAt(0);
        ArrayList<String> smallAns = subSequence(s.substring(1));
        //self work
        for(String ss : smallAns){
            ans.add(ss);
            ans.add(ch + ss);
        }
        return ans;
    }
    public static void main(String[] args) {
        ArrayList<String> ans = subSequence("abcd");
        for(String s : ans){
            System.out.println(s);
        }
    }
}
