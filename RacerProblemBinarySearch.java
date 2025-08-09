public class RacerProblemBinarySearch {
    static boolean isDivisionPossible(int [] arr,int m,int dist){
        int noOfStudents = 1;
       int lastKid = arr[0];
       for(int i=1;i<arr.length;i++){
        if(arr[i]-lastKid>=dist){
            noOfStudents++;
            lastKid = arr[i];
        }
       }
       return noOfStudents>=m;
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
                st = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,4,8,9};
        int m = 3;
        System.out.println(distribute(arr, m));
    }
}