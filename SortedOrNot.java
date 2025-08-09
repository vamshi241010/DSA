public class SortedOrNot {
    static boolean sort(int [] arr,int idx){
        if(idx==arr.length-1){
            return true;
        }
        if(arr[idx]>=arr[idx+1]){
            return false;                           //1 3 2 4 5
        }
        return sort(arr, idx+1);

    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        boolean ans = sort(arr, 0);
        System.out.println(ans);
    }
}
