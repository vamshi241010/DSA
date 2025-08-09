public class CountSort2 {
     static int findmax(int [] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
    static void count(int [] arr){
        int mx = findmax(arr);
         int [] count = new int [mx+1];
      for(int i=0;i<arr.length;i++){
        count[arr[i]]++;
      }
      for(int i=1;i<count.length;i++){
        count[i]+=count[i-1];
      }
    //   for(int i : count){
    //     System.out.println(i);
    //   }
      int [] output = new int[arr.length];
      int k=0;
      for(int i=arr.length-1;i>=0;i--){
        int idx = count[arr[i]]-1;
        output[idx] = arr[i];
        count[arr[i]]--;
      }
      for(int i=0;i<arr.length;i++){
        arr[i] = output[i];
      }
    }
    
    public static void main(String[] args) {
        int [] arr = {4,3,1,5,3,1,3,5};
        count(arr);
        for(int i : arr){
            System.out.println(i);
        }
    }
}
