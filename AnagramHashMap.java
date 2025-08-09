
import java.util.HashMap;
import java.util.Objects;

public class AnagramHashMap {
    static HashMap<Character , Integer> makeFreqMap(String str){
        HashMap<Character ,Integer> mp = new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(mp.containsKey(ch)){
                mp.put(ch,mp.get(ch)+1);
            }
            else{
                mp.put(ch, 1);
            }
        }
        return mp;
    }
    public static boolean isAnagram(String s,String t){
    if(s.length()!=t.length())return false;
    HashMap<Character , Integer> mp1 = makeFreqMap(s);
    HashMap<Character , Integer> mp2 = makeFreqMap(t);
    for(var e : mp1.keySet()){
        if(!Objects.equals(mp1.get(e), mp2.get(e))){
            return false;
        }
    }//m1.equals(m2);
    return true;
    }
    
   public static void main(String[] args) {
    String s = "listen";
    String t = "silent";
   if( AnagramHashMap.isAnagram(s, t)){
    System.out.println("true");
   }
   else{
    System.out.println("false");
   }
   } 
}
