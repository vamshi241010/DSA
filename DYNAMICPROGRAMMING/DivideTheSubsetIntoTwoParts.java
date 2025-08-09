import java.util.Scanner;

public class DivideTheSubsetIntoTwoParts {
    public static boolean Subset(int idx,int target,int []arr){
        if(target==0)return true;
        if(idx==0)return arr[0]==target;
        boolean notPick = Subset(idx-1, target, arr);
        boolean pick = false;
        if(target>=arr[idx]){
            pick = Subset(idx-1, target-arr[idx], arr);
        }
        return pick|notPick;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        int sum = 0;
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            sum = sum+arr[i];
        }
        // System.out.println(sum);
        if(sum%2==0){
        boolean ans = Subset(n-1,sum/2,arr);
        System.out.println(ans);
        }
        else{
            System.out.println("sorry");
        }
    }
}
