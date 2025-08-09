
import java.util.HashMap;

public class TwoSumHashMap {
    public static int[] twoSum(int [] nums,int target){
        int n = nums.length;
        int [] ans = {-1};
        HashMap<Integer , Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            if(mp.containsKey(target-nums[i])){
                int x = mp.get(target-nums[i]);
                ans = new int[]{x,i}; 
            }
            else{
                mp.put(nums[i],i);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,6,1};
      int [] res = twoSum(arr, 0);
      for(int i : res){
        System.out.print(i + " ");
      }
    }
}
