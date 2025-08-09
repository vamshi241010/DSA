import java.util.HashMap;

public class MaxLengthWhoseSumIsZeroHashMap {
    public static int sum(int [] arr,int n){
        HashMap<Integer , Integer> mp = new HashMap<>();
        int max = 0;
        int prefSum = 0;
        mp.put(0,-1);
        for(int i=0;i<arr.length;i++){
            prefSum+=arr[i];
            if(mp.containsKey(prefSum)){
                max = Math.max(max, i-mp.get(prefSum));
            }
            else{
                mp.put(prefSum,i);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int [] arr = {15,-2,2,-8,1,7,10,23};
        int max = sum(arr, 8);
        System.out.println(max);
    }
}
