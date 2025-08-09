
import java.util.Scanner;

public class String1stAndLast {
     public static int first = -1;
        public static int last = -1;
    static void occurence(String s,int idx,char ch){
       
        if(idx==s.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }

        if(s.charAt(idx)==ch){
            if(first==-1){
                first=idx;
            }
            else{
                last=idx;
            }
        }
        occurence(s, idx+1, ch);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        occurence(s,0, 'a');
        
    }
}
