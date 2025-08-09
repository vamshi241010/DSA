import java.util.Scanner;

public class LongestCommonSubSequence {
    public static int Count(int idx1,int idx2,String s1,String s2){
        if(idx1<0||idx2<0){
            return 0;
        }
        if(s1.charAt(idx1)==s2.charAt(idx2)){
             return 1+ Count(idx1-1, idx2-1, s1, s2);
    }
    else{
        return 0+Math.max(Count(idx1-1, idx2, s1, s2),Count(idx1, idx2-1, s1, s2));
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        System.out.println(Count(s1.length()-1,s2.length()-1,s1,s2));
    }
}
