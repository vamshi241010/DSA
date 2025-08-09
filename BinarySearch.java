public class BinarySearch {
static boolean binarySort(int [] arr,int target){
    int st = 0;
    int end = arr.length-1;
    while(st<=end){
        int mid = (st+end)/2;
        if(arr[mid]>target){
            end = mid-1;
        }
        else if(arr[mid]<target){
            st = mid+1;
        }
        else{
         return true;
            }   
         }
         return false;
}
    public static void main(String[] args) {
        int [] arr = {0,5,7,9,12,24,32};
        int target = 0;
        while(target!=10){
        System.out.printf("%d exists in arr %b : \n",target,binarySort(arr, target));
        target++;
        }
    }
}
