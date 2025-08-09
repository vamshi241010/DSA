public class Sorting012 {
    static void swap(int [] arr,int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    static void sort(int [] arr){
        int low =0;
        int mid = 0;
        int high =arr.length-1;
        while(mid<=high){
            if(arr[mid]==0){
                swap(arr,low,mid);
                low++;
                mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                swap(arr,mid,high);
                high--;
            }
        }
    }
    public static void main(String[] args) {
        int [] arr = {2,1,0,2,2,0,0,1,2,1,0};
        sort(arr);
        for(int i : arr){
            System.out.println(i);
        }
    }
}
