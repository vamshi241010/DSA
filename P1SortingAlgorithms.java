public class P1SortingAlgorithms {
    static void swap(int [] arr,int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    static void sort(int [] arr){
        if(arr.length<=1)return;//corner case
        int x=-1;
        int y=-1;
        for(int i=1;i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                if(x==-1){
                    x=i-1;
                    y=i;
                }
                else{
                    y=i;
                }
            }
            
        }
        swap(arr,x,y);
    }
    public static void main(String[] args) {
        int [] arr = {3,8,6,7,5,9,10};
        sort(arr);
        for(int run : arr){
            System.out.println(run);
        }
    }
}
