import java.util.Scanner;

public class Last{
    static int lastOccuence(int [] arr,int n){
        int lastIndex = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==n){
                lastIndex = i;
            }
        }
        return lastIndex;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,5,4,5};
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(lastOccuence(arr,n));
    }
}