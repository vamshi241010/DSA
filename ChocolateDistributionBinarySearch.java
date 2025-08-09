public class ChocolateDistributionBinarySearch {
    static boolean isDivisionPossible(int [] arr,int m,int mxChocolatesAllowed){
        int noOfStudents = 1;
        int choc = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mxChocolatesAllowed)return false;
            if(choc+arr[i]<=mxChocolatesAllowed){
                choc+=arr[i];
            }
            else{
                noOfStudents++;
                choc=arr[i];
            }
        }
        return noOfStudents<=m;
    }
    static int distribute(int [] arr,int m){
        if(arr.length<m)return -1;
        int ans = 0;
        int st = 1;
        int end = (int)1e9;
        while(st<=end){
            int mid = st+(end-st)/2;
            if(isDivisionPossible(arr,m,mid)){
                ans = mid;
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] arr = {5,3,1,4,2};
        int m = 3;
        System.out.println(distribute(arr, m));
    }
}
