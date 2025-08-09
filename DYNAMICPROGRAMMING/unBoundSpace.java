import java.util.Scanner;

public class unBoundSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] w = new int[n];
        int [] v = new int[n];
        System.out.println("enter the weight elements : ");
        for(int i=0;i<n;i++){
            w[i] = sc.nextInt();
        }
        System.out.println("enter the values :");
        for(int i=0;i<n;i++){
            v[i] = sc.nextInt();
        }
        System.out.println("enter the max weight of the bag :");
        int W = sc.nextInt();
       
        int []prev = new int[W+1];
        for(int i=0;i<=W;i++){
            prev[i] = ((int)i/w[0])*v[0];
        }
        for(int index = 1;index<n;index++){
            for(int weight=0;weight<=W;weight++){
              int notPick = prev[weight];
        int pick = Integer.MIN_VALUE;
        if(w[index]<=weight)pick = v[index] + prev[weight-w[index]];
         prev[weight] = Math.max(notPick, pick);   
            }
        }
         System.out.println(prev[W]);
    }
}
