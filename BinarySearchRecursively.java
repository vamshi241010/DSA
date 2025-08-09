public class BinarySearchRecursively {
    static boolean binarySearch(int [] arr,int st,int end,int target){
        if(st>end){
            return false;
        }
        int mid = st+ (end-st)/2;
        if(arr[mid]>target){
           return binarySearch(arr, st, end-1, target);
        }
        else if(arr[mid]<target){
           return binarySearch(arr,mid+1, end, target);
        }
        else{
         return true;
            }   
         }

    public static void main(String[] args) {
      int [] arr = {0,5,7,9,12,24,32};
      boolean flag = binarySearch(arr, 0, arr.length-1,0);
      System.out.println(flag);
    }
}

