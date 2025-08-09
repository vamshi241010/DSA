import java.util.Scanner;

public class RemoveElementInStringByRecursion {
    static String remove(String s,int idx,char ch){
        if(idx==s.length()){
            return "";
        }
        String smallAns = remove(s, idx+1, ch);//bcx
        char currChar = s.charAt(idx);
        if(currChar!=ch) return currChar+ smallAns;//d+bcx
        else return smallAns;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            String ans = remove(s, 0,'a');
            System.out.println(ans);
        }
    }
}
