public class SquareRootBinarySearch {
    static int square(int n){
        int min=0;
        int max =n;
        int ans = -1;
        while(min<=max){
            int mid = min+ (max-min)/2;
            int val=mid*mid;
            if(val<n){
                min = mid+1;
            }
            else if(val>n){
                max = mid-1;
            }
            else{
                return mid;
            }
            ans = mid;
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(square(24));
    }
}
