public class BinarySearchRepetitionFirstOccurence {
static int binarySort(int [] arr,int target){
    int fo = -1;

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
         fo = mid;
         end = mid-1;
            }   
         }
         return fo;
}
    public static void main(String[] args) {
        int [] arr = {0,2,5,5,5,7,7,7,9,12,24,32};
        int target = 5;
        System.out.printf("%d exists in arr %d : \n",target,binarySort(arr, target));
        target++;
    }
}
