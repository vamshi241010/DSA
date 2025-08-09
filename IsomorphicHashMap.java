
import java.util.HashMap;

public class IsomorphicHashMap {
    public static boolean isIsomorphic(String s,String t){
        HashMap<Character , Character> mp = new HashMap<>();
        if(s.length()!=t.length())return false;
        for(int i=0;i<s.length();i++){
            char sCh = s.charAt(i);
            char tCh = t.charAt(i);
            if(!mp.containsKey(sCh)){ 
                mp.put(sCh, tCh);
            }
            else{
                if(mp.get(sCh)!=tCh){
                    return false;
                }
            }
        }
        return true;  
    }
    public static void main(String[] args) {
        String s = "abbcbc";
        String t = "xyywyw";
        if(isIsomorphic(s, t)){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
