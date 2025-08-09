public class SortpositivefollowedByNegative {
    static void sort(int [] arr){
        int left=0;
        int right=arr.length-1;
        while(left<right){
            while(left<arr.length&&arr[left]<0){
            left++;
            }
            while(right>=0&&arr[right]>=0){
                right--;
            }
            if(left<right){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }
    public static void main(String[] args) {
        int [] arr = {19,-20,7,-4,-13,11,0,-5,3};
        sort(arr);
        for(int i : arr){
            System.out.println(i);
        }
    }
}
