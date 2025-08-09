import java.util.*;
public class FrequencyUsingHashmap {
    public static void main(String[] args) {
        Map <Integer ,Integer> mp = new HashMap<>();
        int [] arr = {1,2,3,1,4,1,1,2,2,2,1};
        for(int i=0;i<arr.length;i++){
            if(mp.containsKey(arr[i])){
                mp.put(arr[i], mp.get(arr[i])+1);
            }
            else{
                mp.put(arr[i],1);
            }
        }
        System.out.println(mp);
        System.out.println(mp.size());
        int maxFreq = 0;
        int ans = -1;
        for(var e : mp.entrySet()){
            if(e.getValue()>maxFreq){
                maxFreq = e.getValue();
                ans = e.getKey();
            }
        }
        System.out.println(maxFreq);
        System.out.println(ans);
    }
}
