import java.util.Scanner;

public class CountPartitionWithGivenDiff {
    public static int Count(int idx,int target,int []arr){
        if(target==0)return 1;
        if (idx == 0) {
            if (target == 0 && arr[0] == 0) return 2; // two ways: take it or not
            if (target == 0 || arr[0] == target) return 1;
             return 0;
}
        int notPick = Count(idx-1, target, arr);
        int pick = 0;
        if(arr[idx]<=target)pick = Count(idx-1, target-arr[idx], arr);
        return pick+notPick;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        int total = 0;
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            total+=arr[i];
        }
        int d = sc.nextInt();
        int target;
        if((total-d)%2!=0 || ((total-d)<0)){
            System.out.println("hey i am sorry");
            return;
        }
        target = (total-d)/2;
         int count = Count(n-1,target,arr);
         System.out.println(count);
    }
}
