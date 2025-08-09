

/*
"There are N stones, numbered 0, 1, 2, ..., N-1. For each i (0 <= i < N), the height of Stone i is hi. There is a frog who is initially on Stone 0. He will repeat the following action some number of times to reach Stone N-1:

If the frog is currently on Stone i, jump to Stone i+1 or Stone i+2. Here, a cost of |hi - hj| is incurred, where j is the stone to land on.

Find the minimum possible total cost incurred before the frog reaches Stone N.

Input n=4
arr[] = 10 30 40 20
Output= 30" */
public class FrogJumpByRecursion {
     static int minHeight(int [] h,int size,int idx){
        if(idx==size-1){
            return 0;
        }
    int opt1 = Math.abs(h[idx]-h[idx+1])+minHeight(h, size, idx+1);
     if(idx==size-2) return opt1; 
    int opt2 = Math.abs(h[idx]-h[idx+2])+minHeight(h, size, idx+2);
    return Math.min(opt1,opt2);
}
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        int [] arr ={10,30,40,20};
        int ans = minHeight(arr,arr.length,0);
        System.out.println(ans);
    }
}
