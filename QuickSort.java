public class QuickSort {
    static int piIdx(int [] arr,int st,int end){
        int pivot = arr[st];
        int count = 0;
        for(int i=st+1;i<=end;i++){
            if(arr[i]<=pivot){
                count++;
            }
        }
         int pivot_index = st+count;
        int temp = arr[pivot_index];
        arr[pivot_index] = arr[st];
        arr[st] = temp;
        int i=st;
        int j=end;
        while(i<pivot_index&&j>pivot_index){
        while(arr[i]<=pivot){
            i++;
        }
        while(arr[j]>pivot){
            j--;
        }
        if(i<pivot_index&&j>pivot_index){
            int x = arr[i];
            arr[i]=arr[j];
            arr[j] = x;
            i++;
            j--;
        }
    }
        return pivot_index;
    }
    static void quicksort(int [] arr,int st,int end){
        if(st>=end){
            return;
        }
        int pi = piIdx(arr,st,end);
        quicksort(arr, st, pi-1);
        quicksort(arr,pi+1, end);
    }
    public static void main(String[] args) {
        int [] arr = {6,5,4,3,2,1};
        quicksort(arr, 0, arr.length-1);
        for(int i : arr){
            System.out.println(i);
        }
    }
}
